package ie.atu.cicd1.catalog.service.cicd1catalogservice.controller;

import ie.atu.cicd1.catalog.service.cicd1catalogservice.dto.CreateProductRequest;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.model.Product;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    public List<Product> getProduct(){
        return productService.getAll();
    }

    @GetMapping
    public List<Product> getProducts(){
        return productService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody CreateProductRequest request){
        return productService.create(request);
    }

    @GetMapping("/min-price")
    public List<Product> getByMinimumPrice(
            @RequestParam("price") BigDecimal price) {
        return productService.getByMinimumPrice(price);
    }

    @GetMapping("/by-category")
    public List<Product> getByCategory(
            @RequestParam("name") String categoryName) {
        return productService.getByCategoryName(categoryName);
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable long id){
        return productService.getById(id);
    }
}
