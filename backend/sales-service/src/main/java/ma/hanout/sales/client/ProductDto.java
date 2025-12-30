package ma.hanout.sales.client;

import lombok.Data;

@Data
public class ProductDto {
    private Long id;
    private String nom;
    private Double prix;
    private Integer quantite;
    private Long hanoutId;
}

