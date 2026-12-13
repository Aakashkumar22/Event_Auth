//package com.example.AuthService.controller;
//
//
//import com.example.AuthService.DTO.AddSeatsRequestDto;
//import com.example.AuthService.Model.Event;
//import com.example.AuthService.Service.EventService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/events")
//@RequiredArgsConstructor
//public class EventController {
//
//    private final EventService eventService;
//
//    @PostMapping
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
//        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.createEvent(event));
//    }
//
//    @GetMapping
//    public ResponseEntity<List<Event>> getAllEvents() {
//        return ResponseEntity.ok(eventService.getAllEvents());
//    }
//
////    @GetMapping("/search")
////    public ResponseEntity<List<Event>> searchEvents(@RequestParam String query) {
////        return ResponseEntity.ok(eventService.searchEvents(query));
////    }
//    // should be admin only
//    @PutMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Event> updateEvent(@PathVariable Long id, @RequestBody Event event) {
//        return ResponseEntity.ok(eventService.updateEvent(id, event));
//    }
//
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
//        eventService.deleteEvent(id);
//        return ResponseEntity.noContent().build();
//    }
//
////    @PostMapping("/{id}/add-seats")
////    @PreAuthorize("hasRole('ADMIN')")
////    public ResponseEntity<Void> addSeats(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
////        eventService.addSeats(id, request.get("seats"));
////        return ResponseEntity.ok().build();
////    }
//    @PostMapping("/{id}/add-seats")
//    @PreAuthorize("hasRole('ADMIN')") // Or hasAuthority depending on your config
//    public ResponseEntity<Void> addSeats(
//            @PathVariable Long id,
//            @jakarta.validation.Valid @RequestBody AddSeatsRequestDto request) {
//
//        eventService.addSeats(id, request.getSeats());
//        return ResponseEntity.ok().build();
//    }
//    @GetMapping("/search")
//    public ResponseEntity<List<Event>> searchEvents(
//            @RequestParam(required = false) String name,
//            @RequestParam(required = false) String venue,
//            @RequestParam(required = false) String category,
//            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
//            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
//            @RequestParam(required = false) BigDecimal minPrice,
//            @RequestParam(required = false) BigDecimal maxPrice) {
//
//        return ResponseEntity.ok(eventService.searchEvents(name, venue, category, startDate, endDate, minPrice, maxPrice));
//    }
//
//
//}
