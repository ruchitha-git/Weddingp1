package teamwedding.Weddingp1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class Vendor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vendorid;
    private String vendorname;
    private String vendorcategory;
    private String vendorcity;
    private Long vendorcontact;
    private int vendortrust_score;
    private String vendoravailability;
    private String vendorbackup;
    private String vendorstatus;
}
