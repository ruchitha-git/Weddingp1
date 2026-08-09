package teamwedding.Weddingp1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fid;
    private String rating;
    private String comments;
    private String sentiment_results;
    @ManyToOne
    @JoinColumn(name="gid")
    private Guests guests;
}
