package io.github.nguyenbaochau1990.catalogue;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductDto(Long id, @NotBlank String sku, @NotBlank String name,
        @NotNull @DecimalMin("0.0") BigDecimal price, @Min(0) int stock, Long categoryId,
        String categoryName) {
    static ProductDto from(Product p) {
        Category c = p.getCategory();
        return new ProductDto(p.getId(), p.getSku(), p.getName(), p.getPrice(), p.getStock(),
                c == null ? null : c.getId(), c == null ? null : c.getName());
    }
}
