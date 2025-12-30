package ma.hanout.auth.service;

import ma.hanout.auth.config.JwtUtil;
import ma.hanout.auth.dto.AuthResponse;
import ma.hanout.auth.dto.LoginRequest;
import ma.hanout.auth.dto.RegisterRequest;
import ma.hanout.auth.entity.Hanout;
import ma.hanout.auth.repository.HanoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private HanoutRepository hanoutRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        if (hanoutRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Cet email est déjà utilisé");
        }

        Hanout hanout = new Hanout();
        hanout.setNomMagasin(request.getNomMagasin());
        hanout.setNomProprietaire(request.getNomProprietaire());
        hanout.setEmail(request.getEmail());
        hanout.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        hanout.setRole("HANOUT");

        Hanout savedHanout = hanoutRepository.save(hanout);
        String token = jwtUtil.generateToken(savedHanout);

        return new AuthResponse(
            token,
            savedHanout.getId(),
            savedHanout.getNomMagasin(),
            savedHanout.getEmail(),
            "Inscription réussie"
        );
    }

    public AuthResponse login(LoginRequest request) {
        Hanout hanout = hanoutRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));

        if (!passwordEncoder.matches(request.getMotDePasse(), hanout.getMotDePasse())) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        String token = jwtUtil.generateToken(hanout);

        return new AuthResponse(
            token,
            hanout.getId(),
            hanout.getNomMagasin(),
            hanout.getEmail(),
            "Connexion réussie"
        );
    }
}

