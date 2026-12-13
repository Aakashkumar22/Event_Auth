//package com.example.AuthService.Repository;
//
//
//
//import com.example.AuthService.Model.Event;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//
//
//import com.example.AuthService.Model.Event;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//public interface EventRepository extends JpaRepository<Event, Long> {
//    boolean existsByEventCode(String eventCode);
//
//    // NEW: For upcoming events
//    List<Event> findByDateTimeAfter(LocalDateTime dateTime);
//
//    // NEW: The complete search query
//    @Query("SELECT e FROM Event e WHERE " +
//            "(:name IS NULL OR LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
//            "(:venue IS NULL OR LOWER(e.venue) LIKE LOWER(CONCAT('%', :venue, '%'))) AND " +
//            "(:category IS NULL OR LOWER(e.category) LIKE LOWER(CONCAT('%', :category, '%'))) AND " +
//            "(:startDate IS NULL OR e.dateTime >= :startDate) AND " +
//            "(:endDate IS NULL OR e.dateTime <= :endDate) AND " +
//            "(:minPrice IS NULL OR e.ticketPrice >= :minPrice) AND " +
//            "(:maxPrice IS NULL OR e.ticketPrice <= :maxPrice)")
//    List<Event> searchEvents(
//            @Param("name") String name,
//            @Param("venue") String venue,
//            @Param("category") String category,
//            @Param("startDate") LocalDateTime startDate,
//            @Param("endDate") LocalDateTime endDate,
//            @Param("minPrice") java.math.BigDecimal minPrice,
//            @Param("maxPrice") java.math.BigDecimal maxPrice
//    );
//}
//
//
//
//
////
////public interface EventRepository extends JpaRepository<Event, Long> {
////    boolean existsByEventCode(String eventCode);
////
////
////}
