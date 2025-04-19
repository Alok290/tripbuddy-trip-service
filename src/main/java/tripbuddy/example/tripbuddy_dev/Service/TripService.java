package tripbuddy.example.tripbuddy_dev.Service;

import tripbuddy.example.tripbuddy_dev.Dtos.RequestDto.TripRequest;
import tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto.TripResponse;
import tripbuddy.example.tripbuddy_dev.Exceptions.UserNotFoundExceptions;

import java.util.List;

public interface TripService {
    String createNewTrip(TripRequest tripRequest);

    List<TripResponse> getAllTrips();

    List<TripResponse> getTripsByUserId(Integer userId) throws UserNotFoundExceptions, Exception;

    List<TripResponse> getTripsByUserIdAndTripId(Integer userId,String tripId) throws Exception;

    void deleteTrip(Integer userId, String tripId);
}
