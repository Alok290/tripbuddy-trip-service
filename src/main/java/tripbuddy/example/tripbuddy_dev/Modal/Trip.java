package tripbuddy.example.tripbuddy_dev.Modal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer tripId;
    @Column(nullable = false)
    private Integer userId;  // to create or list  a Trip
    @Column(nullable = false)
    private String destinationName;
//    @Column(nullable = false)
//    private List<String> visitingPlaces; //list of place to visit

//    @Column(nullable = false)
//    private List<String> visitingPlacesImgeList; // images

    @Column(nullable = false)
    private String description; //details of Trip

    @Column(nullable = false)
    private Double totalCost;

    @Column(nullable = false)
    private Date startDate;

    private Date endDate;

    @Column(nullable = false)
    private String timeTaken; //total time taken on Trip

//    private List<String> activitiesImages;

    private Boolean hotelAdded;

    private Double hotelCost;

    private Boolean foodInclude;
    private Double foodCost;

    private Boolean travelingCost;
    private Double travelCost;

    private Double extraCost;

    private Integer noOfPeople;

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL)
    private List<Activity> activityList;

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL)
    private List<Images> imagesList;



}
