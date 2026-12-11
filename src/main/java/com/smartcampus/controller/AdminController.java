package com.smartcampus.controller;

import com.smartcampus.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin
public class AdminController {
    private final UserRepository users;
    private final EventRepository events;
    private final BookingRepository bookings;
    @GetMapping("/stats")
    public Map<String,Object> stats() {
        long students=users.findAll().stream().filter(u->"STUDENT".equals(u.getRole())).count();
        long organizers=users.findAll().stream().filter(u->"ORGANIZER".equals(u.getRole())).count();
        java.math.BigDecimal revenue=bookings.findAll().stream().map(b->b.getAmount()==null?java.math.BigDecimal.ZERO:b.getAmount()).reduce(java.math.BigDecimal.ZERO,java.math.BigDecimal::add);
        return Map.of("totalUsers",users.count(),"students",students,"organizers",organizers,"events",events.count(),"bookings",bookings.count(),"revenue",revenue);
    }
    @GetMapping("/users")
    public Object allUsers(){return users.findAll();}
    @PatchMapping("/users/{id}/status")
    public Object status(@PathVariable Long id,@RequestParam boolean active){com.smartcampus.entity.User u=users.findById(id).orElseThrow();u.setActive(active);return users.save(u);}
}
