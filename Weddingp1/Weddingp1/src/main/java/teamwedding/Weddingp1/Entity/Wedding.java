package teamwedding.Weddingp1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Wedding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  wedding_id;
    private  String bride_name;
    private String groom_name;
    private String wedding_date;
    private String location;
    private Long total_budget;
    private Double venue_cost;
    private Double decoration_cost;
    private Double photography_cost;
    private Double other_cost;
    @ManyToOne
    @JoinColumn(name = "theme_id")
    private Themes themes;
    @ManyToOne
    @JoinColumn(name = "users_id")
    private Users11 users;


}
