//package com.example.AuthService.Service;
//
//
//import com.example.AuthService.Model.*;
//import com.example.AuthService.Repository.BookingRepository;
//import com.example.AuthService.Repository.EventRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class BookingService {
//
//    private final BookingRepository bookingRepository;
//    private final EventRepository eventRepository;
//
//    @Transactional
//    public Booking bookTickets(User user, Long eventId, int tickets) {
//        if (tickets < 1) throw new IllegalArgumentException("Must book at least 1 ticket.");
//
//        Event event = eventRepository.findById(eventId)
//                .orElseThrow(() -> new IllegalArgumentException("Event not found."));
//
//        if (event.getDateTime().isBefore(LocalDateTime.now())) {
//            throw new IllegalArgumentException("Cannot book an event that has already started.");
//        }
//        if (event.getSeatsAvailable() < tickets) {
//            throw new IllegalArgumentException("Not enough seats available.");
//        }
//
//        // Deduct seats
//        event.setSeatsAvailable(event.getSeatsAvailable() - tickets);
//        eventRepository.save(event);
//
//        // Create booking record
//        Booking booking = Booking.builder()
//                .user(user)
//                .event(event)
//                .numberOfTickets(tickets)
//                .totalPrice(event.getTicketPrice().multiply(new BigDecimal(tickets)))
//                .bookingTime(LocalDateTime.now())
//                .status(BookingStatus.CONFIRMED)
//                .build();
//
//        return bookingRepository.save(booking);
//    }
//
//    @Transactional
//    public void cancelBooking(User user, Long bookingId) {
//        Booking booking = bookingRepository.findById(bookingId)
//                .orElseThrow(() -> new IllegalArgumentException("Booking not found."));
//
//        // Only the user who made it can cancel
//        if (!booking.getUser().getId().equals(user.getId())) {
//            throw new IllegalArgumentException("Unauthorized to cancel this booking.");
//        }
//
//        if (booking.getStatus() == BookingStatus.CANCELLED) {
//            throw new IllegalArgumentException("Booking is already cancelled.");
//        }
//
//        if (booking.getEvent().getDateTime().isBefore(LocalDateTime.now())) {
//            throw new IllegalArgumentException("Cannot cancel a booking after the event has started.");
//        }
//
//        // Mark cancelled
//        booking.setStatus(BookingStatus.CANCELLED);
//        bookingRepository.save(booking);
//
//        // Return seats
//        Event event = booking.getEvent();
//        event.setSeatsAvailable(event.getSeatsAvailable() + booking.getNumberOfTickets());
//        eventRepository.save(event);
//    }
//
//    public List<Booking> getUserBookings(User user) {
//        return bookingRepository.findByUser(user);
//    }
//}