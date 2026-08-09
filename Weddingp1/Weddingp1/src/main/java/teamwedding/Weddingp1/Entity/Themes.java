package teamwedding.Weddingp1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name="Themes")
public class Themes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer themeid;
    private String themename;
    private String themecategory;
    private int estimation_cost;
}
