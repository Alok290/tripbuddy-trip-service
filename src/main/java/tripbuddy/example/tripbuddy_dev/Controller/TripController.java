package tripbuddy.example.tripbuddy_dev.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tripbuddy.example.tripbuddy_dev.Dtos.RequestDto.TripRequest;
import tripbuddy.example.tripbuddy_dev.Dtos.ResponseDto.TripResponse;
import tripbuddy.example.tripbuddy_dev.Service.TripService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/trip")
public class TripController {

    private static final Logger log = LoggerFactory.getLogger(TripController.class);

    @Autowired
    private TripService tripService;


    //create trip
    @PostMapping("/create")
    public ResponseEntity<String> createTrip(@RequestBody TripRequest tripRequest) throws Exception{

        log.info("Received request to create trip for userId: {}", tripRequest.getUserId());
        try{
           String response =  tripService.createNewTrip(tripRequest);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.CONFLICT);
        }

    }
    
    //get all trips (paginated)
    @GetMapping("/get/Trips")
    public ResponseEntity<java.util.Map<String, Object>> getAllTrips(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "9") int size
    ) {
        log.info("Get all trips paginated request began");
        try{
            // Call service with null filters for getting all
            java.util.Map<String, Object> response = tripService.getAllTripsPayload(page, size, null, null, null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    // NEW API: Search Trips
    @GetMapping("/search")
    public ResponseEntity<java.util.Map<String, Object>> searchTrips(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "9") int size,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice
    ) {
        log.info("Search trips request began with location: {}, minPrice: {}, maxPrice: {}", location, minPrice, maxPrice);
        try{
            java.util.Map<String, Object> response = tripService.getAllTripsPayload(page, size, location, minPrice, maxPrice);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(null, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/get/trending")
    public ResponseEntity<List<TripResponse>> getTrendingTrips() throws Exception {
        log.info("Get trending trips request began");
        // For now, returning all trips or a subset could act as trending
        List<TripResponse> tripResponse = new ArrayList<>();
        try {
            tripResponse = tripService.getAllTrips(); 
            // In a real scenario, we might sort by views or bookings here
            return new ResponseEntity<>(tripResponse, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(tripResponse, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/get/featured")
    public ResponseEntity<List<TripResponse>> getFeaturedTrips() throws Exception {
        log.info("Get featured trips request began");
        // For now, returning all trips acts as featured
        List<TripResponse> tripResponse = new ArrayList<>();
        try {
            tripResponse = tripService.getAllTrips();
            // Implement simple "Featured" logic if needed, e.g., filter by rating > 4.5
            return new ResponseEntity<>(tripResponse, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(tripResponse, HttpStatus.CONFLICT);
        }
    }


//    get trips by userID
    @GetMapping("/get/trips/{userId}")
    public ResponseEntity<List<TripResponse>> getTripsByUserId(@PathVariable Integer userId)throws Exception{
        log.info("Get all trips by userId request began");
        List<TripResponse> tripResponse = new ArrayList<>();
        if(userId==null){
            log.error("Error while getting the trips by User id:"+null);
            return new ResponseEntity<>(tripResponse,HttpStatus.BAD_GATEWAY);
        }
        try{
            tripResponse = tripService.getTripsByUserId(userId);
            return new ResponseEntity<>(tripResponse,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(tripResponse,HttpStatus.BAD_GATEWAY);
        }
    }

    @GetMapping("/get/trip/{userId}/{tripId}")
    public ResponseEntity<List<TripResponse>> getTripsByUserId(@PathVariable Integer userId, @PathVariable String tripId)throws Exception{
        log.info("Get all trips by userId and userId request began");
        List<TripResponse> tripResponse = new ArrayList<>();
        if(userId==null){
            log.error("Error while getting the trips by User id:"+null);
            return new ResponseEntity<>(tripResponse,HttpStatus.BAD_GATEWAY);
        }
        if(tripId.isBlank()){
            log.error("Error while getting the trips by trip id:"+null);
            return new ResponseEntity<>(tripResponse,HttpStatus.BAD_GATEWAY);
        }
        try{
            tripResponse = tripService.getTripsByUserIdAndTripId(userId,tripId);
            return new ResponseEntity<>(tripResponse,HttpStatus.ACCEPTED);
        }catch (Exception e){
            return new ResponseEntity<>(tripResponse,HttpStatus.BAD_GATEWAY);
        }
    }

    @GetMapping("/get/trip/{tripId}")
    public ResponseEntity<TripResponse> getTripById(@PathVariable String tripId) throws Exception {
        log.info("Get trip by tripId request began for id: {}", tripId);
        try {
            TripResponse tripResponse = tripService.getTripById(tripId);
            return new ResponseEntity<>(tripResponse, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error getting trip: {}", e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{userId}/{tripId}")
    public ResponseEntity<String> deleteTrips(@PathVariable Integer userId, @PathVariable String tripId)throws Exception{
        log.info("delete trip began");
        String response = "";
        if(userId==null){
            log.error("Error while getting the trips by User id:"+null);
            return new ResponseEntity<>(response+"null userId",HttpStatus.BAD_GATEWAY);
        }
        if(tripId.isBlank()){
            log.error("Error while getting the trips by trip id:"+null);
            return new ResponseEntity<>(response+"null tripId",HttpStatus.BAD_GATEWAY);
        }
        try{
            tripService.deleteTrip(userId,tripId);
            return new ResponseEntity<>("Your trip is successfully deleted",HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_GATEWAY);
        }
    }
}
