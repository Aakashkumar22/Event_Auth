//package com.example.AuthService.controller;
//
//
//import com.example.AuthService.Model.Booking;
//import com.example.AuthService.Model.User;
//import com.example.AuthService.Service.BookingService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api")
//@RequiredArgsConstructor
//public class BookingController {
//
//    private final BookingService bookingService;
//
//    @PostMapping("/events/{id}/book")
//    public ResponseEntity<Booking> bookTickets(
//            @PathVariable Long id,
//            @RequestBody Map<String, Integer> request,
//            @AuthenticationPrincipal(expression = "user") User user)
//    {
//
//        int tickets = request.get("tickets");
//        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.bookTickets(user, id, tickets));
//    }
//
//    @GetMapping("/bookings/me")
//    public ResponseEntity<List<Booking>> getMyBookings(@AuthenticationPrincipal (expression = "user")User user) {
//
//        return ResponseEntity.ok(bookingService.getUserBookings(user));
//    }
//
//    @PostMapping("/bookings/{id}/cancel")
//    public ResponseEntity<Void> cancelBooking(
//            @PathVariable Long id,
//            @AuthenticationPrincipal (expression = "user")User user) {
//        bookingService.cancelBooking(user, id);
//        return ResponseEntity.ok().build();
//    }
//}
