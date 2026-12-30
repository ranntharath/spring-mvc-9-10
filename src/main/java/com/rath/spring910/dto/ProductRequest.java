package com.rath.spring910.dto;

public record ProductRequest(
        int id,
        String name,
        float priceIn,
        float priceOut
) {
}
