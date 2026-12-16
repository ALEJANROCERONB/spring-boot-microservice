package com.alejanroceron.logistics;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ShipmentRequest(
    @NotBlank String origin,
    @NotBlank String destination,
    @NotBlank String driver,
    @NotBlank String cargo,
    @Positive BigDecimal weight
) {}
