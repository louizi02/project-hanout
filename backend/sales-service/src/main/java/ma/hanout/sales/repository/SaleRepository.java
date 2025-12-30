package ma.hanout.sales.repository;

import ma.hanout.sales.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

    List<Sale> findByHanoutIdOrderBySaleDateDesc(Long hanoutId);

    Optional<Sale> findByIdAndHanoutId(Long id, Long hanoutId);

    List<Sale> findByHanoutIdAndSaleDateBetween(Long hanoutId, LocalDateTime start, LocalDateTime end);

    @Query("SELECT COALESCE(SUM(s.totalPrice), 0) FROM Sale s WHERE s.hanoutId = :hanoutId")
    Double getTotalSalesByHanout(Long hanoutId);

    @Query("SELECT COALESCE(SUM(s.totalPrice), 0) FROM Sale s WHERE s.hanoutId = :hanoutId AND s.saleDate BETWEEN :start AND :end")
    Double getTotalSalesByHanoutAndPeriod(Long hanoutId, LocalDateTime start, LocalDateTime end);

    long countByHanoutId(Long hanoutId);

    @Query("SELECT s.productName, SUM(s.quantity) as total FROM Sale s WHERE s.hanoutId = :hanoutId GROUP BY s.productName ORDER BY total DESC")
    List<Object[]> getTopSellingProducts(Long hanoutId);
}

