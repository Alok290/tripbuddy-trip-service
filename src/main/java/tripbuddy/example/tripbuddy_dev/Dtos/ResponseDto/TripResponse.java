package tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TripResponse {
    private Integer userId;
    private String TripId;
    private String description;
    private Double totalCost;
    private String  Image;
    private Date startDate;
    private Date endDate;
}
