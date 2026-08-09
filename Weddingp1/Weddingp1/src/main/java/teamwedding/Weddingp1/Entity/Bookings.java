package teamwedding.Weddingp1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Bookings {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long bid;
    private Date bookingdate;
    private int amount;
    private String status;
    @ManyToOne
    @JoinColumn(name="wid")
    private Wedding wedding;
    @ManyToOne
    @JoinColumn(name="vendorid")
    private Vendor vendor;

}
