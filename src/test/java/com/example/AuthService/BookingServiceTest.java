//package com.example.AuthService;
//
//import com.example.AuthService.Model.*;
//import com.example.AuthService.Repository.BookingRepository;
//import com.example.AuthService.Repository.EventRepository;
//import com.example.AuthService.Service.BookingService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//public class BookingServiceTest {
//
//    @Mock
//    private BookingRepository bookingRepository;
//
//    @Mock
//    private EventRepository eventRepository;
//
//    @InjectMocks
//    private BookingService bookingService;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    // --- BOOKING TESTS ---
//
//    @Test
//    void bookTickets_ShouldThrowException_WhenTicketsLessThanOne() {
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            bookingService.bookTickets(new User(), 1L, 0);
//        });
//        assertEquals("Must book at least 1 ticket.", exception.getMessage());
//    }
//
//    @Test
//    void bookTickets_ShouldThrowException_WhenEventIsInPast() {
//        Event event = new Event();
//        event.setDateTime(LocalDateTime.now().minusDays(1));
//
//        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            bookingService.bookTickets(new User(), 1L, 2);
//        });
//        assertEquals("Cannot book an event that has already started.", exception.getMessage());
//    }
//
//    @Test
//    void bookTickets_ShouldThrowException_WhenNotEnoughSeats() {
//        Event event = new Event();
//        event.setSeatsAvailable(5);
//        event.setDateTime(LocalDateTime.now().plusDays(1));
//
//        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            bookingService.bookTickets(new User(), 1L, 10);
//        });
//        assertEquals("Not enough seats available.", exception.getMessage());
//    }
//
//    @Test
//    void bookTickets_ShouldDeductSeatsAndCalculatePrice_WhenValid() {
//        Event event = new Event();
//        event.setSeatsAvailable(50);
//        event.setTicketPrice(new BigDecimal("100.00"));
//        event.setDateTime(LocalDateTime.now().plusDays(1));
//
//        when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
//        when(bookingRepository.save(any(Booking.class))).thenAnswer(i -> i.getArgument(0));
//
//        Booking booking = bookingService.bookTickets(new User(), 1L, 2);
//
//        assertEquals(48, event.getSeatsAvailable()); // Seat deduction
//        assertEquals(new BigDecimal("200.00"), booking.getTotalPrice()); // 2 * 100
//        verify(eventRepository, times(1)).save(event);
//    }
//
//    // --- CANCELLATION TESTS ---
//
//    @Test
//    void cancelBooking_ShouldThrowException_WhenUserDoesNotOwnBooking() {
//        User user1 = new User(); user1.setId(1L);
//        User user2 = new User(); user2.setId(2L);
//
//        Booking booking = new Booking();
//        booking.setUser(user1);
//
//        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            bookingService.cancelBooking(user2, 1L); // user2 trying to cancel user1's booking
//        });
//        assertEquals("Unauthorized to cancel this booking.", exception.getMessage());
//    }
//
//    @Test
//    void cancelBooking_ShouldThrowException_WhenAlreadyCancelled() {
//        User user = new User(); user.setId(1L);
//
//        Booking booking = new Booking();
//        booking.setUser(user);
//        booking.setStatus(BookingStatus.CANCELLED); // Already cancelled
//
//        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            bookingService.cancelBooking(user, 1L);
//        });
//        assertEquals("Booking is already cancelled.", exception.getMessage());
//    }
//
//    @Test
//    void cancelBooking_ShouldThrowException_WhenEventHasStarted() {
//        User user = new User(); user.setId(1L);
//        Event event = new Event();
//        event.setDateTime(LocalDateTime.now().minusDays(1)); // Past event
//
//        Booking booking = new Booking();
//        booking.setUser(user);
//        booking.setEvent(event);
//        booking.setStatus(BookingStatus.CONFIRMED);
//
//        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            bookingService.cancelBooking(user, 1L);
//        });
//        assertEquals("Cannot cancel a booking after the event has started.", exception.getMessage());
//    }
//
//    @Test
//    void cancelBooking_ShouldMarkCancelledAndReturnSeats_WhenValid() {
//        User user = new User(); user.setId(1L);
//
//        Event event = new Event();
//        event.setSeatsAvailable(10);
//        event.setDateTime(LocalDateTime.now().plusDays(1)); // Future event
//
//        Booking booking = new Booking();
//        booking.setUser(user);
//        booking.setEvent(event);
//        booking.setNumberOfTickets(2);
//        booking.setStatus(BookingStatus.CONFIRMED);
//
//        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
//
//        bookingService.cancelBooking(user, 1L);
//
//        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
//        assertEquals(12, event.getSeatsAvailable()); // Seats returned (10 + 2)
//        verify(eventRepository, times(1)).save(event);
//        verify(bookingRepository, times(1)).save(booking);
//    }
//}