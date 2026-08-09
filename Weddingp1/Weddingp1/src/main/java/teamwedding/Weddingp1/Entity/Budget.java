package teamwedding.Weddingp1.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long optimize_id;

    private Double total_budget;

    private Double predicated_expense;

    private String savings_suggestion;

    private String budget_status;

    @ManyToOne
    @JoinColumn(name = "wedding_id")
    private Wedding wedding;
}