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
