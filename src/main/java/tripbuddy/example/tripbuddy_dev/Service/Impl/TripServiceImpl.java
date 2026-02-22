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

import org.springframework.stereotype.Service;

@Service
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
        List<Trip> tripList = tripRepository.findAll();
        return TripTransformations.convertIntoResponseEntity(tripList);
    }
    
    @Override
    public java.util.Map<String, Object> getAllTripsPayload(int page, int size, String location, Double minPrice, Double maxPrice) {
        log.info("get all trips paginated began (page={}, size={}, location={}, priceRange={}-{})", page, size, location, minPrice, maxPrice);
        org.springframework.data.domain.Pageable paging = org.springframework.data.domain.PageRequest.of(page, size);
        
        // Handle empty location strings as null
        if (location != null && location.trim().isEmpty()) {
            location = null;
        }

        org.springframework.data.domain.Page<Trip> pageT = tripRepository.findAllFiltered(location, minPrice, maxPrice, paging);
        
        List<TripResponse> content = TripTransformations.convertIntoResponseEntity(pageT.getContent());
        
        java.util.Map<String, Object> response = new java.util.HashMap<>();
        response.put("content", content);
        response.put("currentPage", pageT.getNumber());
        response.put("totalItems", pageT.getTotalElements());
        response.put("totalPages", pageT.getTotalPages());
        
        return response;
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
        tripList = tripRepository.findByUserIdAndTripId(userId, Integer.parseInt(tripId));
        if(!tripList.isEmpty()){
            return TripTransformations.convertIntoResponseEntity(tripList);
        }
        else{
            throw new UserNotFoundExceptions("The given user id or trip id is not valid");
        }
    }

    @Override
    public TripResponse getTripById(String tripId) throws Exception {
        Trip trip = tripRepository.findByTripId(Integer.parseInt(tripId));
        if(trip != null){
            // Improve transformation to handle single object instead of list if needed, 
            // but for now reusing list transform and picking first, or just creating new DTO
            // TripTransformations only has convertIntoResponseEntity(List).
            // Let's create a single converter or wrap in list.
            List<Trip> singleList = new ArrayList<>();
            singleList.add(trip);
            return TripTransformations.convertIntoResponseEntity(singleList).get(0);
        }
        else{
            throw new RuntimeException("Trip not found with id: " + tripId);
        }
    }

    @Override
    public void deleteTrip(Integer userId, String tripId) {

    }
}
