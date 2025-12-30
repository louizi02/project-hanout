package ma.hanout.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
        System.out.println("\nAPI Gateway démarré sur http://localhost:8080");
        System.out.println("Routes disponibles :");
        System.out.println("  - /api/auth/** → auth-service");
        System.out.println("  - /api/products/** → product-service");
        System.out.println("  - /api/sales/** → sales-service");
    }
}

