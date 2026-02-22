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
    private String Image;
    private Date startDate;
    private Date endDate;
    
    // New fields for Cards
    private String destinationName;
    private Integer noOfPeople;
    private Double rating; // Placeholder or actual if available
    private Integer reviews; // Placeholder
    private String category; // e.g., ADVENTURE, BEACH (derived or hardcoded for now)
    private String duration; // e.g., "5 days"
}
