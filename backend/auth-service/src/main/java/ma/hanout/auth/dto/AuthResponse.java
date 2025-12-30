package ma.hanout.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Long hanoutId;
    private String nomMagasin;
    private String email;
    private String message;

    public AuthResponse(String token, Long hanoutId, String nomMagasin, String email) {
        this.token = token;
        this.hanoutId = hanoutId;
        this.nomMagasin = nomMagasin;
        this.email = email;
    }
}

