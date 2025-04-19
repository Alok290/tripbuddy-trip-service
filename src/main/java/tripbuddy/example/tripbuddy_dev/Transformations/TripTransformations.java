package tripbuddy.example.tripbuddy_dev.Transformations;

import tripbuddy.example.tripbuddy_dev.Dtos.RequestDto.TripRequest;
import tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto.TripResponse;
import tripbuddy.example.tripbuddy_dev.Enum.ImageType;
import tripbuddy.example.tripbuddy_dev.Modal.Images;
import tripbuddy.example.tripbuddy_dev.Modal.Trip;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;



public class TripTransformations {
    public static List<TripResponse>  convertIntoResponseEntity(List<Trip> tripList){
        List<TripResponse>  tripResponse = new ArrayList<>();
        for (Trip trip : tripList) {
            String imageUrl = (trip.getImagesList() != null && !trip.getImagesList().isEmpty())
                    ? trip.getImagesList().get(0).getImageUrl()
                    : null;
            TripResponse response = TripResponse.builder()
                    .userId(trip.getUserId())
                    .TripId(trip.getTripId())
                    .description(trip.getDescription())
                    .Image(imageUrl)
                    .totalCost(trip.getTotalCost())
                    .startDate(trip.getStartDate())
                    .endDate(trip.getEndDate())
                    // add more fields if needed
                    .build();
            tripResponse.add(response);
        }
        return tripResponse;
    }

    public static Trip convertIntoTripEntity(TripRequest tripRequest) {

        List<String> imageList = tripRequest.getImageUrls();
        List<Images> image = new ArrayList<>();
        for(String imag :imageList){
            Images img = new Images();
            img.setTripId(tripRequest.getTripId());
            img.setUserId(tripRequest.getUserId());
            img.setImageType(ImageType.OTHER);
        }
        Trip trip = Trip.builder()
                .userId(tripRequest.getUserId())
                .description(tripRequest.getDescription())
                .startDate(tripRequest.getStartDate())
                .endDate(tripRequest.getEndDate())
                .destinationName(tripRequest.getDestinationName())
                .totalCost(tripRequest.getTotalCost())
                .noOfPeople(tripRequest.getNoOfPeople())
                .build();
        return trip;
    }
//    public static List<TripResponse> convertIntoResponseEntity(List<Trip> tripList) {
//    }
}
