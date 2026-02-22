package tripbuddy.example.tripbuddy_dev.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tripbuddy.example.tripbuddy_dev.Modal.Trip;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip,Integer> {
    List<Trip> findByUserId(Integer userId);

    List<Trip> findByUserIdAndTripId(Integer userId, Integer tripId);
    Trip findByTripId(Integer tripId);
    
    // Filtered Query
    @org.springframework.data.jpa.repository.Query("SELECT t FROM Trip t WHERE " +
           "(:location IS NULL OR LOWER(t.destinationName) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:minPrice IS NULL OR t.totalCost >= :minPrice) AND " +
           "(:maxPrice IS NULL OR t.totalCost <= :maxPrice)")
    org.springframework.data.domain.Page<Trip> findAllFiltered(
            @org.springframework.data.repository.query.Param("location") String location,
            @org.springframework.data.repository.query.Param("minPrice") Double minPrice,
            @org.springframework.data.repository.query.Param("maxPrice") Double maxPrice,
            org.springframework.data.domain.Pageable pageable
    );
}
