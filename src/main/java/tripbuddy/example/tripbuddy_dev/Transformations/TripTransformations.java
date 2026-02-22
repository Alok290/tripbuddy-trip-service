package tripbuddy.example.tripbuddy_dev.Transformations;

import tripbuddy.example.tripbuddy_dev.Dtos.RequestDto.TripRequest;
import tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto.TripResponse;
import tripbuddy.example.tripbuddy_dev.Enum.ImageType;
import tripbuddy.example.tripbuddy_dev.Modal.Activity;
import tripbuddy.example.tripbuddy_dev.Modal.Images;
import tripbuddy.example.tripbuddy_dev.Modal.Trip;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class TripTransformations {
    public static List<TripResponse>  convertIntoResponseEntity(List<Trip> tripList){
        List<TripResponse>  tripResponse = new ArrayList<>();
        for (Trip trip : tripList) {
            String imageUrl = (trip.getImagesList() != null && !trip.getImagesList().isEmpty())
                    ? trip.getImagesList().get(0).getImageUrl()
                    : null;
            TripResponse response = TripResponse.builder()
                    .userId(trip.getUserId())
                    .TripId(String.valueOf(trip.getTripId()))
                    .description(trip.getDescription())
                    .Image(imageUrl)
                    .totalCost(trip.getTotalCost())
                    .startDate(trip.getStartDate())
                    .endDate(trip.getEndDate())
                    .destinationName(trip.getDestinationName())
                    .noOfPeople(trip.getNoOfPeople())
                    .duration(trip.getTimeTaken())
                    // Setting defaults/placeholders as these might not be in Entity yet
                    .rating(4.5) 
                    .reviews(10)
                    .category("ADVENTURE")
                    .build();
            tripResponse.add(response);
        }
        return tripResponse;
    }

    public static Trip convertIntoTripEntity(TripRequest tripRequest) {

        Trip trip = Trip.builder()
                .userId(tripRequest.getUserId())
                .description(tripRequest.getDescription())
                .startDate(tripRequest.getStartDate())
                .endDate(tripRequest.getEndDate())
                .destinationName(tripRequest.getDestinationName())
                .totalCost(tripRequest.getTotalCost())
                .noOfPeople(tripRequest.getNoOfPeople())
                // Mapping missing fields to prevent NULL constraints
                .hotelCost(tripRequest.getHotelCost() != null ? tripRequest.getHotelCost() : 0.0)
                .hotelAdded(tripRequest.getHotelAdded() != null ? tripRequest.getHotelAdded() : false)
                .foodCost(tripRequest.getFoodCost() != null ? tripRequest.getFoodCost() : 0.0)
                .foodInclude(tripRequest.getFoodInclude() != null ? tripRequest.getFoodInclude() : false)
                .travelCost(tripRequest.getTravelCost() != null ? tripRequest.getTravelCost() : 0.0)
                .travelingCost(tripRequest.getTravelingCost() != null ? tripRequest.getTravelingCost() : false)
                .extraCost(tripRequest.getExtraCost() != null ? tripRequest.getExtraCost() : 0.0)
                .build();

        // Calculate timeTaken
        if (tripRequest.getStartDate() != null && tripRequest.getEndDate() != null) {
            long diffInMillies = Math.abs(tripRequest.getEndDate().getTime() - tripRequest.getStartDate().getTime());
            long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
            trip.setTimeTaken(diff + " days");
        } else {
            trip.setTimeTaken("N/A");
        }

        // Handle Images
        List<String> requestImages = tripRequest.getImageUrls();
        List<Images> imagesList = new ArrayList<>();
        if (requestImages != null) {
            for (String splitImg : requestImages) {
                Images img = new Images();
                img.setUserId(tripRequest.getUserId());
                img.setImageUrl(splitImg);
                img.setImageType(ImageType.OTHER);
                img.setTrip(trip); // Link back to parent
                imagesList.add(img);
            }
        }
        trip.setImagesList(imagesList);

        // Handle Activities
        List<String> requestActivities = tripRequest.getActivities();
        List<Activity> activityList = new ArrayList<>();
        if (requestActivities != null) {
            for (String actName : requestActivities) {
                Activity activity = new Activity();
                activity.setActivity(actName);
                activity.setUserId(String.valueOf(tripRequest.getUserId()));
                activity.setTrip(trip); // Link back to parent
                activityList.add(activity);
            }
        }
        trip.setActivityList(activityList);

        return trip;
    }
}
