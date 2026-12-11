package com.smartcampus.controller;

import com.smartcampus.entity.Booking;
import com.smartcampus.entity.Event;
import com.smartcampus.repository.BookingRepository;
import com.smartcampus.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin
public class BookingController {
    private final BookingRepository bookings;
    private final EventRepository events;

    @GetMapping
    public List<Booking> all() { return bookings.findAll(); }

    @GetMapping("/user/{userId}")
    public List<Booking> forUser(@PathVariable Long userId) { return bookings.findByUserId(userId); }

    @PostMapping
    @Transactional
    public Booking create(@RequestBody Booking incoming) {
        Event event=events.findById(incoming.getEventId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Event not found"));
        int quantity=incoming.getQuantity()==null?1:incoming.getQuantity();
        if (!"PUBLISHED".equalsIgnoreCase(event.getStatus())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Event is not available");
        if (quantity<1 || event.getAvailableSeats()==null || quantity>event.getAvailableSeats())
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Not enough seats available");
        event.setAvailableSeats(event.getAvailableSeats()-quantity);
        events.save(event);
        incoming.setQuantity(quantity);
        incoming.setAmount(event.getTicketPrice()==null?java.math.BigDecimal.ZERO:event.getTicketPrice().multiply(java.math.BigDecimal.valueOf(quantity)));
        incoming.setStatus("CONFIRMED");
        incoming.setTicketNumber("TKT-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
        incoming.setBookingReference("BK-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
        incoming.setBookingDate(LocalDateTime.now());
        return bookings.save(incoming);
    }

    @PatchMapping("/{id}/cancel")
    public Booking cancel(@PathVariable Long id) {
        Booking booking=bookings.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found"));
        if (!"CANCELLED".equals(booking.getStatus())) {
            booking.setStatus("CANCELLED");
            events.findById(booking.getEventId()).ifPresent(event -> {
                event.setAvailableSeats((event.getAvailableSeats()==null?0:event.getAvailableSeats())+booking.getQuantity());
                events.save(event);
            });
        }
        return bookings.save(booking);
    }
}
