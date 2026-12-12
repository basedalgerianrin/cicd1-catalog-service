# cicd1-catalog-service

Spring Boot Catalog service (port 8081) with JPA and an H2 file database (`catalogdb`).

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/products` | List all products |
| GET | `/products/{id}` | Get one product |
| POST | `/products` | Create a product in an existing category |
| GET | `/products/min-price?price=100` | JPQL: products with price >= value, cheapest first |
| GET | `/products/by-category?name=Computers` | JPQL JOIN over `Product.category`, case-insensitive |

### POST /products

`categoryId` must be the id of an existing category. A missing or unknown `categoryId` returns HTTP 400 and no product is created.

```json
{
  "name": "Keyboard",
  "price": 79.99,
  "categoryId": 2
}
```
## Lab 9: Mockito and MockMvc tests

### How to run the tests
In IntelliJ: Maven tool window > Lifecycle > test.
From a terminal: `./mvnw test`

The tests in `ProductServiceTest` and `ProductControllerTest` do not need a running server or database.

### Reflection questions

**1. What is the difference between `@Mock` and `@MockitoBean`?**
- @Mock comes from Mockito and creates a fake object in a unit test, where Springboot is not Started.
- @MockitoBean creates a fake and puts it into Spring, replacing the real object, in a slice test.

**2. Why does `ProductServiceTest` mock two repositories?**
- ProductService needs two repositories in its constructor. 
- In create, it uses the category repository to check and the product repository to save. 
- Both are mocked so they didn't need a real database or Spring.

**3. Why is checking only for HTTP 200 not enough?**
- because 200 doesn't check if the contents are right. It just checks if request was successful.

**4. Why do we verify that `save()` is never called?**
- because we need to check if the rejected product is never recorded in the Product database. a 400 error doesn't alone prove that.

**5. Would these tests detect a wrong JPQL JOIN? What test would be needed?**
-No
-The repository was mocked, so the real query never ran. 
- You would need a repository test (@DataJpaTest) that saves products in real categories and checks that only the correct ones are returned.
