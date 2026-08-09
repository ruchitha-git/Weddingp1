package teamwedding.Weddingp1.Repositotary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import teamwedding.Weddingp1.Entity.Vendor;

@Repository
public interface VendorRepo extends JpaRepository <Vendor,Long> {
}
