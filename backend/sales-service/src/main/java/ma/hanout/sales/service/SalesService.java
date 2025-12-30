package ma.hanout.sales.service;

import ma.hanout.sales.client.ProductClient;
import ma.hanout.sales.client.ProductDto;
import ma.hanout.sales.dto.SaleRequest;
import ma.hanout.sales.dto.SaleResponse;
import ma.hanout.sales.dto.SalesStats;
import ma.hanout.sales.entity.Sale;
import ma.hanout.sales.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalesService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private ProductClient productClient;

    public List<SaleResponse> getAllSales(Long hanoutId) {
        return saleRepository.findByHanoutIdOrderBySaleDateDesc(hanoutId)
                .stream()
                .map(SaleResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public SaleResponse getSaleById(Long id, Long hanoutId) {
        Sale sale = saleRepository.findByIdAndHanoutId(id, hanoutId)
                .orElseThrow(() -> new RuntimeException("Vente introuvable"));
        return SaleResponse.fromEntity(sale);
    }

    public SaleResponse createSale(SaleRequest request, Long hanoutId) {
        ProductDto product;
        try {
            product = productClient.getProduct(request.getProductId(), hanoutId);
        } catch (Exception e) {
            throw new RuntimeException("Produit introuvable ou erreur de connexion au service produits");
        }

        if (product.getQuantite() < request.getQuantity()) {
            throw new RuntimeException("Stock insuffisant. Disponible : " + product.getQuantite());
        }

        Sale sale = new Sale();
        sale.setProductId(product.getId());
        sale.setProductName(product.getNom());
        sale.setQuantity(request.getQuantity());
        sale.setUnitPrice(product.getPrix());
        sale.setTotalPrice(product.getPrix() * request.getQuantity());
        sale.setHanoutId(hanoutId);
        sale.setNotes(request.getNotes());

        Sale savedSale = saleRepository.save(sale);
        return SaleResponse.fromEntity(savedSale);
    }

    public SalesStats getSalesStats(Long hanoutId) {
        SalesStats stats = new SalesStats();

        stats.setTotalSales(saleRepository.countByHanoutId(hanoutId));
        stats.setTotalRevenue(saleRepository.getTotalSalesByHanout(hanoutId));

        LocalDateTime todayStart = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.now().with(LocalTime.MAX);
        stats.setTodayRevenue(saleRepository.getTotalSalesByHanoutAndPeriod(hanoutId, todayStart, todayEnd));

        LocalDateTime weekStart = LocalDateTime.now().minusDays(7).with(LocalTime.MIN);
        stats.setWeekRevenue(saleRepository.getTotalSalesByHanoutAndPeriod(hanoutId, weekStart, todayEnd));

        LocalDateTime monthStart = LocalDateTime.now().minusDays(30).with(LocalTime.MIN);
        stats.setMonthRevenue(saleRepository.getTotalSalesByHanoutAndPeriod(hanoutId, monthStart, todayEnd));

        if (stats.getTotalSales() > 0) {
            stats.setAverageSaleAmount(stats.getTotalRevenue() / stats.getTotalSales());
        } else {
            stats.setAverageSaleAmount(0.0);
        }

        return stats;
    }

    public List<SaleResponse> getSalesByPeriod(Long hanoutId, LocalDateTime start, LocalDateTime end) {
        return saleRepository.findByHanoutIdAndSaleDateBetween(hanoutId, start, end)
                .stream()
                .map(SaleResponse::fromEntity)
                .collect(Collectors.toList());
    }
}

