package ma.hanout.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Le nom du magasin est obligatoire")
    @Size(min = 3, max = 100, message = "Le nom du magasin doit contenir entre 3 et 100 caractères")
    private String nomMagasin;

    @NotBlank(message = "Le nom du propriétaire est obligatoire")
    @Size(min = 3, max = 100, message = "Le nom du propriétaire doit contenir entre 3 et 100 caractères")
    private String nomProprietaire;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
    private String motDePasse;
}

