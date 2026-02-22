package tripbuddy.example.tripbuddy_dev.Service;

import tripbuddy.example.tripbuddy_dev.Dtos.RequestDto.TripRequest;
import tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto.TripResponse;
import tripbuddy.example.tripbuddy_dev.Exceptions.UserNotFoundExceptions;

import java.util.List;

public interface TripService {
    String createNewTrip(TripRequest tripRequest);

    List<TripResponse> getAllTrips();
    
    // Paginated version with filters
    java.util.Map<String, Object> getAllTripsPayload(int page, int size, String location, Double minPrice, Double maxPrice);

    List<TripResponse> getTripsByUserId(Integer userId) throws UserNotFoundExceptions, Exception;

    List<TripResponse> getTripsByUserIdAndTripId(Integer userId,String tripId) throws Exception;

    TripResponse getTripById(String tripId) throws Exception;

    void deleteTrip(Integer userId, String tripId);
}
