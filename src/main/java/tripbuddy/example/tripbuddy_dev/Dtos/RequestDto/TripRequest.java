package tripbuddy.example.tripbuddy_dev.Dtos.RequestDto;
import jakarta.annotation.security.DenyAll;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TripRequest {
    private Integer userId;
    private String tripId;
    private String destinationName;
    private String description;
    private Double totalCost;
    private Date startDate;
    private Date endDate;
    private String timeTaken;
    private Boolean hotelAdded;
    private Double hotelCost;
    private Boolean foodInclude;
    private Double foodCost;
    private Boolean travelingCost;
    private Double travelCost;
    private Double extraCost;
    private Integer noOfPeople;
    private List<String> activities;
    private List<String> visitingPalaces;
    private List<String> activityImageUrls;
    private List<String> imageUrls;


}
