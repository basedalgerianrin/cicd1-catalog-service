package ie.atu.cicd1.catalog.service.cicd1catalogservice.repository;

import ie.atu.cicd1.catalog.service.cicd1catalogservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
        SELECT p
        FROM Product p
        WHERE p.price >= :minPrice
        ORDER BY p.price ASC
        """)
    List<Product> findByMinimumPrice(
        @Param("minPrice") BigDecimal minPrice);

    @Query("""
        SELECT p
        FROM Product p
        JOIN p.category c
        WHERE LOWER(c.name) = LOWER(:categoryName)
        ORDER BY p.price ASC
        """)
    List<Product> findByCategoryName(
        @Param("categoryName") String categoryName);
}
