package ra.md4_ss07_ex06.model.entity;

import lombok.*;
import javax.persistence.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;
    @Column(nullable = false, unique = true)
    private String taskName;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private boolean status;
}
