//package com.example.AuthService;
//
//
//
//import com.example.AuthService.Model.Event;
//import com.example.AuthService.Repository.EventRepository;
//import com.example.AuthService.Service.EventService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//public class EventServiceTest {
//
//    @Mock
//    private EventRepository eventRepository;
//
//    @InjectMocks
//    private EventService eventService;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void createEvent_ShouldThrowException_WhenEventCodeExists() {
//        // Arrange
//        Event event = new Event();
//        event.setEventCode("CODE-123");
//        event.setDateTime(LocalDateTime.now().plusDays(1));
//
//        when(eventRepository.existsByEventCode("CODE-123")).thenReturn(true);
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            eventService.createEvent(event);
//        });
//        assertEquals("Event code already exists: CODE-123", exception.getMessage());
//    }
//
//    @Test
//    void createEvent_ShouldThrowException_WhenEventIsInPast() {
//        // Arrange
//        Event event = new Event();
//        event.setEventCode("CODE-456");
//        event.setDateTime(LocalDateTime.now().minusDays(1)); // Past date
//
//        when(eventRepository.existsByEventCode("CODE-456")).thenReturn(false);
//
//        // Act & Assert
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            eventService.createEvent(event);
//        });
//        assertEquals("Cannot create an event in the past.", exception.getMessage());
//    }
//
//    @Test
//    void createEvent_ShouldSaveEvent_WhenValid() {
//        // Arrange
//        Event event = new Event();
//        event.setEventCode("CODE-789");
//        event.setDateTime(LocalDateTime.now().plusDays(1));
//        event.setSeatsAvailable(100); // <-- ADD THIS LINE
//        event.setTicketPrice(new BigDecimal("50.00")); // Good practice to set this too
//
//        when(eventRepository.existsByEventCode("CODE-789")).thenReturn(false);
//        when(eventRepository.save(event)).thenReturn(event);
//
//        // Act
//        Event savedEvent = eventService.createEvent(event);
//
//        // Assert
//        assertNotNull(savedEvent);
//        assertEquals("CODE-789", savedEvent.getEventCode());
//        verify(eventRepository, times(1)).save(event);
//    }
//}
