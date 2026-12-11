package com.smartcampus.controller;

import com.smartcampus.entity.Event;
import com.smartcampus.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@CrossOrigin
public class EventController {
    private final EventRepository events;

    @GetMapping
    public List<Event> all() { return events.findAll(); }

    @GetMapping("/{id}")
    public Event one(@PathVariable Long id) {
        return events.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found"));
    }

    @PostMapping
    public Event create(@RequestBody Event event) {
        event.setAvailableSeats(event.getCapacity());
        if (event.getOrganizerId()==null) event.setOrganizerId(1L);
        if (event.getCategoryId()==null) event.setCategoryId(1L);
        if (event.getStatus()==null) event.setStatus("DRAFT");
        return events.save(event);
    }

    @PutMapping("/{id}")
    public Event update(@PathVariable Long id, @RequestBody Event incoming) {
        Event event = one(id);
        incoming.setId(id);
        if (incoming.getAvailableSeats()==null) incoming.setAvailableSeats(incoming.getCapacity());
        return events.save(incoming);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { events.deleteById(id); }

    @PatchMapping("/{id}/publish")
    public Event publish(@PathVariable Long id) {
        Event event=one(id); event.setStatus("PUBLISHED"); return events.save(event);
    }
}
