package ma.hanout.sales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.hanout.sales.entity.Sale;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleResponse {
    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    private Double unitPrice;
    private Double totalPrice;
    private Long hanoutId;
    private LocalDateTime saleDate;
    private String notes;

    public static SaleResponse fromEntity(Sale sale) {
        SaleResponse response = new SaleResponse();
        response.setId(sale.getId());
        response.setProductId(sale.getProductId());
        response.setProductName(sale.getProductName());
        response.setQuantity(sale.getQuantity());
        response.setUnitPrice(sale.getUnitPrice());
        response.setTotalPrice(sale.getTotalPrice());
        response.setHanoutId(sale.getHanoutId());
        response.setSaleDate(sale.getSaleDate());
        response.setNotes(sale.getNotes());
        return response;
    }
}

