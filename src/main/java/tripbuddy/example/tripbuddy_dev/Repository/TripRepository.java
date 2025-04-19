package tripbuddy.example.tripbuddy_dev.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tripbuddy.example.tripbuddy_dev.Modal.Trip;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip,String> {
    List<Trip> findByUserId(Integer userId);

    List<Trip> findByUserIdAndTripId(Integer userId, String tripId);
}
