package io.github.nguyenbaochau1990.catalogue;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRepository repo;

    @Mock
    CategoryRepository categoryRepo;

    @InjectMocks
    ProductService service;

    @Test
    void searchWithoutCriteriaReturnsAll() {
        when(repo.findAll()).thenReturn(List.of(
                new Product("SKU-1", "Brake pads", new BigDecimal("49.99"), 10),
                new Product("SKU-2", "Oil filter", new BigDecimal("12.99"), 5)));

        List<ProductDto> result = service.search(null, null, null);

        assertThat(result).hasSize(2);
        assertThat(result.get(0).name()).isEqualTo("Brake pads");
    }

    @Test
    void getByIdNotFoundThrowsException() {
        when(repo.findById(9999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(9999L))
                .isInstanceOf(ProductNotFoundException.class);
    }
}