package ie.atu.cicd1.catalog.service.cicd1catalogservice.dto;

import java.math.BigDecimal;

public record CreateProductRequest(
        String name,
        BigDecimal price,
        Long categoryId
) { }
