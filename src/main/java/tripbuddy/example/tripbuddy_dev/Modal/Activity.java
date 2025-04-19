package tripbuddy.example.tripbuddy_dev.Modal;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer activityId;

    private String userId;

    private String activity;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private Trip trip;
}
