package ma.hanout.auth.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "hanoute")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hanout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom du magasin est obligatoire")
    @Column(nullable = false, length = 100)
    private String nomMagasin;

    @NotBlank(message = "Le nom du propriétaire est obligatoire")
    @Column(nullable = false, length = 100)
    private String nomProprietaire;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Column(nullable = false)
    private String motDePasse;

    @Column(nullable = false)
    private String role = "HANOUT";

    @Column(name = "date_inscription")
    private LocalDateTime dateInscription;

    @PrePersist
    protected void onCreate() {
        dateInscription = LocalDateTime.now();
    }
}

