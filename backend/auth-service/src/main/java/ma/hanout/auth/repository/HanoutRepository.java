package ma.hanout.auth.repository;

import ma.hanout.auth.entity.Hanout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HanoutRepository extends JpaRepository<Hanout, Long> {

    Optional<Hanout> findByEmail(String email);

    boolean existsByEmail(String email);
}

