package com.rath.spring910.dto;

public record ProductRequest(
        Integer id,
        String name,
        Float priceIn,
        Float priceOut
) {
}
