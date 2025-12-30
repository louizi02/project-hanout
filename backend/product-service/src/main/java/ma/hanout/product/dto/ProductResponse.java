package ma.hanout.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.hanout.product.entity.Product;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String nom;
    private Double prix;
    private Integer quantite;
    private Long hanoutId;
    private LocalDateTime dateAjout;
    private LocalDateTime dateModification;
    private String statut;

    public static ProductResponse fromEntity(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setNom(product.getNom());
        response.setPrix(product.getPrix());
        response.setQuantite(product.getQuantite());
        response.setHanoutId(product.getHanoutId());
        response.setDateAjout(product.getDateAjout());
        response.setDateModification(product.getDateModification());
        
        if (product.getQuantite() == 0) {
            response.setStatut("Rupture");
        } else if (product.getQuantite() <= 10) {
            response.setStatut("Stock faible");
        } else {
            response.setStatut("Disponible");
        }
        
        return response;
    }
}

