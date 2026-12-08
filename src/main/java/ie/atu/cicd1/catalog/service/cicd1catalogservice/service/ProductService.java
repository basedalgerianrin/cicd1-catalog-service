package ie.atu.cicd1.catalog.service.cicd1catalogservice.service;


import ie.atu.cicd1.catalog.service.cicd1catalogservice.model.Product;
import ie.atu.cicd1.catalog.service.cicd1catalogservice.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository repository) {
        this.productRepository = repository;
    }

    public List<Product> getAll(){
        return productRepository.findAll();
    }

    public Product create(Product product){
        product.setId(null);
        //null for now. We use DTO's next week so this will disappear naturally

        return productRepository.save(product);
    }
    public Product getById(long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product with id " + id + " not found!"));
    }

    public List<Product> getByMinimumPrice(BigDecimal minPrice) {
        return productRepository.findByMinimumPrice(minPrice);
    }



}
