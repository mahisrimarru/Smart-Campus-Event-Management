package com.smartcampus.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "events")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="event_id")
    private Long id;
    @Column(name="event_title", nullable=false)
    private String title;
    @Column(length=4000)
    private String description;
    private String category;
    @Column(name="poster_url")
    private String imageUrl;
    private LocalDate eventDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String venue;
    @Column(name="total_capacity")
    private Integer capacity;
    @Column(name="available_tickets")
    private Integer availableSeats;
    private BigDecimal ticketPrice;
    private LocalDate registrationDeadline;
    @Column(name="event_status")
    private String status = "DRAFT";
    private String organizerName;
    @Column(name="organizer_id")
    private Long organizerId;
    @Column(name="category_id")
    private Long categoryId;
    private boolean featured;
}
