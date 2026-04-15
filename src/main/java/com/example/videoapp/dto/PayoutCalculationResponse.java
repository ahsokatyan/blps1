package com.example.videoapp.dto;

import java.math.BigDecimal;

public class PayoutCalculationResponse {

    private boolean payoutCreated;
    private boolean thresholdReached;
    private BigDecimal thresholdAmount;
    private BigDecimal totalAmount;
    private PayoutResponse payout;
    private String message;

    public boolean isPayoutCreated() {
        return payoutCreated;
    }

    public void setPayoutCreated(boolean payoutCreated) {
        this.payoutCreated = payoutCreated;
    }

    public boolean isThresholdReached() {
        return thresholdReached;
    }

    public void setThresholdReached(boolean thresholdReached) {
        this.thresholdReached = thresholdReached;
    }

    public BigDecimal getThresholdAmount() {
        return thresholdAmount;
    }

    public void setThresholdAmount(BigDecimal thresholdAmount) {
        this.thresholdAmount = thresholdAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public PayoutResponse getPayout() {
        return payout;
    }

    public void setPayout(PayoutResponse payout) {
        this.payout = payout;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
