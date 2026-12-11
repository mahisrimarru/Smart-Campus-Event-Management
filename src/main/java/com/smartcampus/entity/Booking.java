package com.smartcampus.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="booking_id")
    private Long id;
    private Long userId;
    private Long eventId;
    private Integer quantity;
    @Column(name="total_amount")
    private BigDecimal amount;
    @Column(name="booking_status")
    private String status;
    private String ticketNumber;
    @Column(name="booking_reference")
    private String bookingReference;
    @Column(name="booking_date")
    private LocalDateTime bookingDate;
}
