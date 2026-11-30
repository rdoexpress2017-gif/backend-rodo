package com.hyperplane.rodo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderRequestDTO(
        @NotBlank String clientId,
        @NotBlank String motoboyId,
        String requesterName,
        @NotNull @Valid AddressDTO originAddress,
        @NotNull @Valid AddressDTO destinationAddress,
        @NotNull @Positive Double routeDistanceKm,
        @NotNull @Positive BigDecimal amount,
        Instant createdAt
) {
    public OrderRequestDTO(
            String clientId,
            String motoboyId,
            String requesterName,
            AddressDTO originAddress,
            AddressDTO destinationAddress,
            Double routeDistanceKm,
            BigDecimal amount
    ) {
        this(clientId, motoboyId, requesterName, originAddress, destinationAddress, routeDistanceKm, amount, null);
    }

    public OrderRequestDTO(
            String clientId,
            String motoboyId,
            AddressDTO originAddress,
            AddressDTO destinationAddress,
            Double routeDistanceKm,
            BigDecimal amount
    ) {
        this(clientId, motoboyId, null, originAddress, destinationAddress, routeDistanceKm, amount, null);
    }
}
