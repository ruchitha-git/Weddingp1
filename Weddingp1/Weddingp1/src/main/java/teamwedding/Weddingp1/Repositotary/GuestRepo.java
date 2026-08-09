package teamwedding.Weddingp1.Repositotary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import teamwedding.Weddingp1.Entity.Guests;

@Repository
public interface GuestRepo extends JpaRepository<Guests,Long> {
}
