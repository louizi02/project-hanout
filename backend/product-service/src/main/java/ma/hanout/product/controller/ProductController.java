package ma.hanout.product.controller;

import jakarta.validation.Valid;
import ma.hanout.product.dto.ProductRequest;
import ma.hanout.product.dto.ProductResponse;
import ma.hanout.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    private Long getHanoutId(String hanoutIdHeader) {
        if (hanoutIdHeader == null) {
            throw new RuntimeException("Non autorisé");
        }
        return Long.parseLong(hanoutIdHeader);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(@RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        Long hanoutId = getHanoutId(hanoutIdHeader);
        List<ProductResponse> products = productService.getAllProducts(hanoutId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(
            @PathVariable Long id,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        try {
            Long hanoutId = getHanoutId(hanoutIdHeader);
            ProductResponse product = productService.getProductById(id, hanoutId);
            return ResponseEntity.ok(product);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> createProduct(
            @Valid @RequestBody ProductRequest request,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        try {
            Long hanoutId = getHanoutId(hanoutIdHeader);
            ProductResponse product = productService.createProduct(request, hanoutId);
            return ResponseEntity.status(HttpStatus.CREATED).body(product);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        try {
            Long hanoutId = getHanoutId(hanoutIdHeader);
            ProductResponse product = productService.updateProduct(id, request, hanoutId);
            return ResponseEntity.ok(product);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        try {
            Long hanoutId = getHanoutId(hanoutIdHeader);
            productService.deleteProduct(id, hanoutId);
            return ResponseEntity.ok(new SuccessResponse("Produit supprimé avec succès"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(e.getMessage()));
        }
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<ProductResponse>> getLowStockProducts(
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        Long hanoutId = getHanoutId(hanoutIdHeader);
        List<ProductResponse> products = productService.getLowStockProducts(hanoutId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/stats")
    public ResponseEntity<ProductService.StockStats> getStockStats(
            @RequestHeader("X-Hanout-Id") String hanoutIdHeader) {
        Long hanoutId = getHanoutId(hanoutIdHeader);
        ProductService.StockStats stats = productService.getStockStats(hanoutId);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Product Service is running");
    }

    private static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }

    private static class SuccessResponse {
        private String message;

        public SuccessResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }
}

