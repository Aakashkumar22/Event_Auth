//package com.example.AuthService.Service;
//
//
//
//import com.example.AuthService.Model.Event;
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
//public class EventService {
//
//    private final EventRepository eventRepository;
//
//    @Transactional
//    public Event createEvent(Event event) {
//        if (eventRepository.existsByEventCode(event.getEventCode())) {
//            throw new IllegalArgumentException("Event code already exists: " + event.getEventCode());
//        }
//        if (event.getDateTime().isBefore(LocalDateTime.now())) {
//            throw new IllegalArgumentException("Cannot create an event in the past.");
//        }
//        if (event.getSeatsAvailable() < 0) {
//            throw new IllegalArgumentException("Seats cannot be negative.");
//        }
//        return eventRepository.save(event);
//    }
//
//    public List<Event> getAllEvents() {
//        return eventRepository.findAll(); // In reality, we'd filter out past events here
//    }
//
//    @Transactional
//    public Event updateEvent(Long id, Event updatedEvent) {
//        Event existing = eventRepository.findById(id)
//                .orElseThrow(() -> new IllegalArgumentException("Event not found"));
//
//        if (!existing.getEventCode().equals(updatedEvent.getEventCode()) &&
//                eventRepository.existsByEventCode(updatedEvent.getEventCode())) {
//            throw new IllegalArgumentException("Event code already exists.");
//        }
//
//        existing.setName(updatedEvent.getName());
//        existing.setVenue(updatedEvent.getVenue());
//        existing.setCategory(updatedEvent.getCategory());
//        existing.setDateTime(updatedEvent.getDateTime());
//        existing.setTicketPrice(updatedEvent.getTicketPrice());
//        existing.setSeatsAvailable(updatedEvent.getSeatsAvailable());
//        existing.setEventCode(updatedEvent.getEventCode());
//
//        return eventRepository.save(existing);
//    }
//
//    @Transactional
//    public void deleteEvent(Long id) {
//        eventRepository.deleteById(id);
//    }
//
//    @Transactional
//    public void addSeats(Long id, int seats) {
//        if (seats <= 0) throw new IllegalArgumentException("Must add at least 1 seat.");
//        Event event = eventRepository.findById(id).orElseThrow();
//        event.setSeatsAvailable(event.getSeatsAvailable() + seats);
//        eventRepository.save(event);
//    }
//
//    // Note: The PDF mentions a search endpoint. We'll add a simple filter here for now.
//    // should be searchable
//    public List<Event> searchEvents(String query) {
//        // To keep it simple, we'll just return all for now.
//        // In a real app, you'd use @Query in the repository or Specification API.
//        return eventRepository.findAll();
//    }
//    public List<Event> searchEvents(String name, String venue, String category,
//                                    LocalDateTime startDate, LocalDateTime endDate,
//                                    BigDecimal minPrice, BigDecimal maxPrice) {
//        return eventRepository.searchEvents(name, venue, category, startDate, endDate, minPrice, maxPrice);
//    }
//    public List<Event> getAllUpcomingEvents() {
//        return eventRepository.findByDateTimeAfter(LocalDateTime.now());
//    }
//
//}