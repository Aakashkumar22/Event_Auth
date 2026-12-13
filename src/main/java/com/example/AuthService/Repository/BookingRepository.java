package com.example.AuthService.Repository;



import com.example.AuthService.Model.Booking;
import com.example.AuthService.Model.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @EntityGraph(attributePaths = { "user", "event" })
    List<Booking> findByUser(User user);

    @Override
    @EntityGraph(attributePaths = { "user", "event" })
    Optional<Booking> findById(Long bookingId);

    long countByEventId(Long eventId);
}
