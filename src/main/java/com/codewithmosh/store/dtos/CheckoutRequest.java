package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class CheckoutRequest {
    @NotNull(message = "CartId is required")
    private UUID cartId;
}
