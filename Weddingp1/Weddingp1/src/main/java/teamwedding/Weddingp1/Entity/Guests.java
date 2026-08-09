package teamwedding.Weddingp1.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "guests")
public class Guests {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long gid;

    private String guest_name;

    private Long phone_num;

    @Column(columnDefinition = "LONGTEXT")
    private String QR_CODE;

    private String attend_status;

    private String seat_num;

    @ManyToOne
    @JoinColumn(name = "wid")
    @JsonIgnoreProperties({
            "guests",
            "users",
            "themes"
    })
    private Wedding wedding;
}