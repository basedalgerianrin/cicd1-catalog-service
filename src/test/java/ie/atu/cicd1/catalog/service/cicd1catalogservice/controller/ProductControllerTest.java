package ie.atu.cicd1.catalog.service.cicd1catalogservice.controller;

import ie.atu.cicd1.catalog.service.cicd1catalogservice.controller.ProductController;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.model.Product;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.service.ProductService;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.model.Category;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.dto.CreateProductRequest;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void returnsProductsAsJson() throws Exception {
        // Arrange
        BigDecimal price = new BigDecimal("100");
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(productService.getByMinimumPrice(price)).thenReturn(List.of(laptop));

        // Act and Assert
        mockMvc.perform(get("/products/min-price").param("price", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"));
        verify(productService).getByMinimumPrice(price);
    }
    @Test
    void missingPriceReturnsBadRequest() throws Exception {
        // send the request with no price, and expect 400
        mockMvc.perform(get("/products/min-price")).andExpect(status().isBadRequest());

        // prove the chef was never bothered
        verifyNoInteractions(productService);
    }
    @Test
    void returnsProductsByCategory() throws Exception {
        // Arrange
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setCategory(new Category(1L, "Computers"));
        // your when line goes here
        when(productService. getByCategoryName("Computers")).thenReturn(List.of(laptop));

        // Act and Assert
        // your mockMvc and verify lines go here
        mockMvc.perform(get("/products/by-category").param("name", "Computers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[0].category.name").value("Computers"));
        verify(productService).getByCategoryName("Computers");
    }
    @Test
    void createsProductReturnsCreated() throws Exception {
        // Arrange
        CreateProductRequest request = new CreateProductRequest("Keyboard", new BigDecimal("79.99"), 2L);
        Product keyboard = new Product();
        keyboard.setName("Keyboard");
        keyboard.setPrice(new BigDecimal("79.99"));
        keyboard.setCategory(new Category(2L, "Accessories"));
        when(productService.create(request)).thenReturn(keyboard);

        // Act and Assert
        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"name":"Keyboard", "price":79.99, "categoryId":2}
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Keyboard"))
                .andExpect(jsonPath("$.category.name").value("Accessories"));
        verify(productService).create(request);
    }
}