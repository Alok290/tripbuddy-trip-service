package tripbuddy.example.tripbuddy_dev.Modal;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tripbuddy.example.tripbuddy_dev.Enum.ImageType;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Images {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer imageId;

    private Integer userId;

    private String tripId;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private ImageType imageType;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private Trip trip;

}
