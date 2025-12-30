package ma.hanout.sales.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "L'ID du produit est obligatoire")
    @Column(name = "product_id", nullable = false)
    private Long productId;

    @NotBlank(message = "Le nom du produit est obligatoire")
    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @NotNull(message = "La quantité est obligatoire")
    @Min(value = 1, message = "La quantité doit être au moins 1")
    @Column(nullable = false)
    private Integer quantity;

    @NotNull(message = "Le prix unitaire est obligatoire")
    @Min(value = 0, message = "Le prix unitaire doit être positif")
    @Column(name = "unit_price", nullable = false)
    private Double unitPrice;

    @NotNull(message = "Le prix total est obligatoire")
    @Column(name = "total_price", nullable = false)
    private Double totalPrice;

    @NotNull(message = "L'ID du hanout est obligatoire")
    @Column(name = "hanout_id", nullable = false)
    private Long hanoutId;

    @Column(name = "sale_date")
    private LocalDateTime saleDate;

    @Column(length = 500)
    private String notes;

    @PrePersist
    protected void onCreate() {
        saleDate = LocalDateTime.now();
        if (totalPrice == null && quantity != null && unitPrice != null) {
            totalPrice = quantity * unitPrice;
        }
    }
}

