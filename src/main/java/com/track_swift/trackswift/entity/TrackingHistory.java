package com.track_swift.trackswift.entity;

import com.track_swift.trackswift.enums.ParcelStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class TrackingHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ParcelStatus status;

    private String location;
    private String remarks;
    private LocalDate timestamp;
}
