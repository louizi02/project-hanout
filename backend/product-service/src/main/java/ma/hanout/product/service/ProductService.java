package ma.hanout.product.service;

import ma.hanout.product.dto.ProductRequest;
import ma.hanout.product.dto.ProductResponse;
import ma.hanout.product.entity.Product;
import ma.hanout.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<ProductResponse> getAllProducts(Long hanoutId) {
        return productRepository.findByHanoutId(hanoutId)
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public ProductResponse getProductById(Long id, Long hanoutId) {
        Product product = productRepository.findByIdAndHanoutId(id, hanoutId)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
        return ProductResponse.fromEntity(product);
    }

    public ProductResponse createProduct(ProductRequest request, Long hanoutId) {
        Product product = new Product();
        product.setNom(request.getNom());
        product.setPrix(request.getPrix());
        product.setQuantite(request.getQuantite());
        product.setHanoutId(hanoutId);

        Product savedProduct = productRepository.save(product);
        return ProductResponse.fromEntity(savedProduct);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request, Long hanoutId) {
        Product product = productRepository.findByIdAndHanoutId(id, hanoutId)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        product.setNom(request.getNom());
        product.setPrix(request.getPrix());
        product.setQuantite(request.getQuantite());

        Product updatedProduct = productRepository.save(product);
        return ProductResponse.fromEntity(updatedProduct);
    }

    public void deleteProduct(Long id, Long hanoutId) {
        Product product = productRepository.findByIdAndHanoutId(id, hanoutId)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
        productRepository.delete(product);
    }

    public List<ProductResponse> getLowStockProducts(Long hanoutId) {
        return productRepository.findByHanoutIdAndQuantiteLessThanEqual(hanoutId, 10)
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public StockStats getStockStats(Long hanoutId) {
        List<Product> products = productRepository.findByHanoutId(hanoutId);
        
        long total = products.size();
        long disponible = products.stream().filter(p -> p.getQuantite() > 10).count();
        long stockFaible = products.stream().filter(p -> p.getQuantite() > 0 && p.getQuantite() <= 10).count();
        long rupture = products.stream().filter(p -> p.getQuantite() == 0).count();
        
        return new StockStats(total, disponible, stockFaible, rupture);
    }

    public static class StockStats {
        private long total;
        private long disponible;
        private long stockFaible;
        private long rupture;

        public StockStats(long total, long disponible, long stockFaible, long rupture) {
            this.total = total;
            this.disponible = disponible;
            this.stockFaible = stockFaible;
            this.rupture = rupture;
        }

        public long getTotal() { return total; }
        public long getDisponible() { return disponible; }
        public long getStockFaible() { return stockFaible; }
        public long getRupture() { return rupture; }
    }
}

