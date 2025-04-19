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

        log.info("Received request to create trip for userId: {}");
        try{
           String response =  tripService.createNewTrip(tripRequest);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.CONFLICT);
        }

    }
    
    //get all trips
    @GetMapping("/get/Trips")
    public ResponseEntity<List<TripResponse>> getAllTrips()throws Exception{
        log.info("Get all trips request began");
        List<TripResponse> tripResponse = new ArrayList<>();
        try{
            tripResponse = tripService.getAllTrips();
            return new ResponseEntity<>(tripResponse,HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(tripResponse,HttpStatus.CONFLICT);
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
