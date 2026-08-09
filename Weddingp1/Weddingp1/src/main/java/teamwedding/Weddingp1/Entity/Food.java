package teamwedding.Weddingp1.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estimated_id;
    private  int quest_count;
    private  Long veg_count;
    private Long non_veg_count;
    private  Long estimated_food_cost;
    private  Long veg_plate_cost;
    private  Long non_veg_plate_cost;

    @ManyToOne
    @JoinColumn(name = "wedding_id")
    @JsonIgnore
    private Wedding wedding;


}


