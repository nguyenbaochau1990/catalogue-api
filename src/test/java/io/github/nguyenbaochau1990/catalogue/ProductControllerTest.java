package io.github.nguyenbaochau1990.catalogue;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    MockMvcTester mvc;

    @MockitoBean
    ProductService service;

    @Test
    void getAllReturns200WithProducts() {
        when(service.search(null, null, null)).thenReturn(List.of(
                new ProductDto(1L, "SKU-1", "Brake pads", new BigDecimal("49.99"), 10, 1L, "Freinage")));

        assertThat(mvc.get().uri("/api/products"))
                .hasStatusOk()
                .bodyJson()
                .extractingPath("$[0].name")
                .isEqualTo("Brake pads");
    }

    @Test
    void getOneNotFoundReturns404() {
        when(service.getById(9999L)).thenThrow(new ProductNotFoundException(9999L));

        assertThat(mvc.get().uri("/api/products/{id}", 9999))
                .hasStatus(404);
    }

    @Test
    void createWithBlankSkuReturns400() {
        String body = """
                {"sku":"","name":"Brake pads","price":49.99,"stock":10}
                """;

        assertThat(mvc.post().uri("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .hasStatus(400);
    }
}