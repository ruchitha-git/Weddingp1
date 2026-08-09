package teamwedding.Weddingp1.Repositotary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import teamwedding.Weddingp1.Entity.Users11;

import java.util.Optional;

@Repository
public interface Users11Repo extends JpaRepository<Users11, Long> {

    Optional<Users11> findByEmail(String email);

}