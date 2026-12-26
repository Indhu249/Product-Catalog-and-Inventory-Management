package com.example.TrailProject.Controller;

import com.example.TrailProject.Entity.Product;
import com.example.TrailProject.Service.ProductService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/product")
@Tag(name = "Product", description = "Product catalog and inventory operations")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Redirect the application root to Swagger UI; keep this utility route out of API docs.
    @Hidden
    @GetMapping("/")
    public ResponseEntity<Void> home() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/swagger-ui/index.html"))
                .build();
    }

    // Used by the hosting platform as a lightweight health/message endpoint.
    // Keep it available without displaying it as a product API operation in Swagger.
    @Hidden
    @GetMapping("/fetch")
    public String welcome() {
        return "Hello from Springboot application";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product add(@Valid @RequestBody ProductRequest request) {
        return service.addProduct(request);
    }

    @GetMapping
    public List<Product> list() {
        return service.getProducts();
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable long id) {
        return service.getProduct(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable long id, @Valid @RequestBody ProductRequest request) {
        return service.modifyProduct(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.deleteProduct(id);
    }
}
