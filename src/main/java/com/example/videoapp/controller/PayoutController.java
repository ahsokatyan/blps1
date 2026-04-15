package com.example.videoapp.controller;

import com.example.videoapp.dto.CalculatePayoutRequest;
import com.example.videoapp.dto.PayoutCalculationResponse;
import com.example.videoapp.dto.PayoutResponse;
import com.example.videoapp.mapper.PayoutMapper;
import com.example.videoapp.service.PayoutService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payouts")
public class PayoutController {

    private final PayoutService payoutService;
    private final PayoutMapper payoutMapper;

    public PayoutController(PayoutService payoutService, PayoutMapper payoutMapper) {
        this.payoutService = payoutService;
        this.payoutMapper = payoutMapper;
    }

    @PostMapping("/calculate")
    public PayoutCalculationResponse calculate(@Valid @RequestBody CalculatePayoutRequest request) {
        return payoutService.calculate(request);
    }

    @GetMapping
    public List<PayoutResponse> getPayouts(@RequestParam Long authorId) {
        return payoutService.getByAuthorId(authorId).stream()
                .map(payoutMapper::toResponse)
                .toList();
    }

    @PostMapping("/{id}/pay")
    public PayoutResponse pay(@PathVariable Long id) {
        return payoutMapper.toResponse(payoutService.pay(id));
    }
}
