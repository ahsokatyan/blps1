package com.example.videoapp.service;

import com.example.videoapp.dto.CalculatePayoutRequest;
import com.example.videoapp.dto.PayoutCalculationResponse;
import com.example.videoapp.entity.Payout;
import com.example.videoapp.entity.PayoutStatus;
import com.example.videoapp.entity.User;
import com.example.videoapp.entity.VideoMetric;
import com.example.videoapp.exception.BadRequestException;
import com.example.videoapp.exception.NotFoundException;
import com.example.videoapp.mapper.PayoutMapper;
import com.example.videoapp.repository.PayoutRepository;
import com.example.videoapp.repository.VideoMetricRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PayoutService {

    private final PayoutRepository payoutRepository;
    private final VideoMetricRepository videoMetricRepository;
    private final UserService userService;
    private final PayoutMapper payoutMapper;
    private final BigDecimal minPayoutAmount;

    public PayoutService(PayoutRepository payoutRepository,
                         VideoMetricRepository videoMetricRepository,
                         UserService userService,
                         PayoutMapper payoutMapper,
                         @Value("${app.payout.min-amount}") BigDecimal minPayoutAmount) {
        this.payoutRepository = payoutRepository;
        this.videoMetricRepository = videoMetricRepository;
        this.userService = userService;
        this.payoutMapper = payoutMapper;
        this.minPayoutAmount = minPayoutAmount;
    }

    @Transactional
    public PayoutCalculationResponse calculate(CalculatePayoutRequest request) {
        if (request.getPeriodEnd().isBefore(request.getPeriodStart())) {
            throw new BadRequestException("periodEnd must be greater than or equal to periodStart");
        }

        User user = userService.getById(request.getAuthorId());
        List<VideoMetric> metrics = videoMetricRepository
                .findByVideo_Author_IdAndCalculatedFalseAndPeriodStartGreaterThanEqualAndPeriodEndLessThanEqual(
                        user.getId(), request.getPeriodStart(), request.getPeriodEnd());

        BigDecimal totalAmount = metrics.stream()
                .map(VideoMetric::getEstimatedRevenue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        PayoutCalculationResponse response = new PayoutCalculationResponse();
        response.setThresholdAmount(minPayoutAmount);
        response.setTotalAmount(totalAmount);

        if (totalAmount.compareTo(minPayoutAmount) < 0) {
            response.setThresholdReached(false);
            response.setPayoutCreated(false);
            response.setMessage("Payout threshold not reached");
            return response;
        }

        Payout payout = new Payout();
        payout.setAuthor(user);
        payout.setPeriodStart(request.getPeriodStart());
        payout.setPeriodEnd(request.getPeriodEnd());
        payout.setAmount(totalAmount);
        payout.setStatus(PayoutStatus.PENDING);
        payoutRepository.save(payout);

        metrics.forEach(metric -> metric.setCalculated(true));

        response.setThresholdReached(true);
        response.setPayoutCreated(true);
        response.setPayout(payoutMapper.toResponse(payout));
        response.setMessage("Payout created");
        return response;
    }

    @Transactional(readOnly = true)
    public List<Payout> getByAuthorId(Long authorId) {
        userService.getById(authorId);
        return payoutRepository.findByAuthor_IdOrderByCreatedAtDesc(authorId);
    }

    @Transactional
    public Payout pay(Long id) {
        Payout payout = payoutRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Payout with id " + id + " not found"));
        if (payout.getStatus() != PayoutStatus.PENDING) {
            throw new BadRequestException("Only payouts in PENDING status can be paid");
        }
        payout.setStatus(PayoutStatus.PAID);
        payout.setPaidAt(LocalDateTime.now());
        return payout;
    }
}
