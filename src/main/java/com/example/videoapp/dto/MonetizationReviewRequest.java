package com.example.videoapp.dto;

import jakarta.validation.constraints.NotNull;

public class MonetizationReviewRequest {

    @NotNull
    private Boolean allowed;

    public Boolean getAllowed() {
        return allowed;
    }

    public void setAllowed(Boolean allowed) {
        this.allowed = allowed;
    }
}
