package tripbuddy.example.tripbuddy_dev.Service.Impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import tripbuddy.example.tripbuddy_dev.Dtos.RequestDto.TripRequest;
import tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto.TripResponse;
import tripbuddy.example.tripbuddy_dev.Exceptions.UserNotFoundExceptions;
import tripbuddy.example.tripbuddy_dev.Modal.Trip;
import tripbuddy.example.tripbuddy_dev.Repository.TripRepository;
import tripbuddy.example.tripbuddy_dev.Service.TripService;
import tripbuddy.example.tripbuddy_dev.Transformations.TripTransformations;

import java.util.ArrayList;
import java.util.List;

public class TripServiceImpl implements TripService {

    private static final Logger log = LoggerFactory.getLogger(TripServiceImpl.class);
    @Autowired
    private TripRepository tripRepository;
    @Override
    public String createNewTrip(TripRequest tripRequest) {
        log.info("createNewTrip began {}:");
        //check if userId is present or not

//        convert tripREquest into trip model
        Trip trip = TripTransformations.convertIntoTripEntity(tripRequest);
        tripRepository.save(trip);
        return "Your trip is successfully created!";
    }

    @Override
    public List<TripResponse> getAllTrips() {
        log.info("get all trip list began in service layer");
        List<Trip> tripList = new ArrayList<>();
        tripList = tripRepository.findAll();
        return TripTransformations.convertIntoResponseEntity(tripList);
    }

    @Override
    public List<TripResponse> getTripsByUserId(Integer userId) throws Exception {
        List<Trip> tripList = new ArrayList<>();
        tripList = tripRepository.findByUserId(userId);
        if(!tripList.isEmpty()){
            return TripTransformations.convertIntoResponseEntity(tripList);
        }
       else{
           throw new UserNotFoundExceptions("The given user id is not valid");
        }
    }

    @Override
    public List<TripResponse> getTripsByUserIdAndTripId(Integer userId,String tripId) throws Exception {
        List<Trip> tripList = new ArrayList<>();
        tripList = tripRepository.findByUserIdAndTripId(userId,tripId);
        if(!tripList.isEmpty()){
            return TripTransformations.convertIntoResponseEntity(tripList);
        }
        else{
            throw new UserNotFoundExceptions("The given user id or trip id is not valid");
        }
    }

    @Override
    public void deleteTrip(Integer userId, String tripId) {

    }
}
