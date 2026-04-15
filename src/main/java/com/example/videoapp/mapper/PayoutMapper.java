package com.example.videoapp.mapper;

import com.example.videoapp.dto.PayoutResponse;
import com.example.videoapp.entity.Payout;
import org.springframework.stereotype.Component;

@Component
public class PayoutMapper {

    public PayoutResponse toResponse(Payout payout) {
        PayoutResponse response = new PayoutResponse();
        response.setId(payout.getId());
        response.setAuthorId(payout.getAuthor().getId());
        response.setPeriodStart(payout.getPeriodStart());
        response.setPeriodEnd(payout.getPeriodEnd());
        response.setAmount(payout.getAmount());
        response.setStatus(payout.getStatus());
        response.setCreatedAt(payout.getCreatedAt());
        response.setPaidAt(payout.getPaidAt());
        return response;
    }
}
