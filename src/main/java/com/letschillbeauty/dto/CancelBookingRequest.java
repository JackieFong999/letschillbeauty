package com.letschillbeauty.dto;

import jakarta.validation.constraints.NotNull;

public class CancelBookingRequest {

    @NotNull
    private String cancellationReason;

    public CancelBookingRequest() {
    }

    public CancelBookingRequest(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }
}
