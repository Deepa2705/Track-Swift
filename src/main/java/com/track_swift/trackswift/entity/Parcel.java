package com.track_swift.trackswift.entity;

import com.track_swift.trackswift.dto.request.AddressRequestDTO;
import com.track_swift.trackswift.dto.response.AddressResponseDTO;
import com.track_swift.trackswift.enums.ParcelStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Parcel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Long trackingNumber;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "origin_address_id")
    private Address origin;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "destination_address_id")
    private Address destination;

    private Double parcelWeight;
    private String parcelType;

    @Enumerated(EnumType.STRING)
    private ParcelStatus status = ParcelStatus.CREATED;

    private LocalDateTime expectedDeliveryDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String deliveryAgent;

    @PrePersist
    protected void onCreate() {
        if (this.trackingNumber == null) {
            // Example: current timestamp + random 3-digit suffix
            this.trackingNumber = System.currentTimeMillis() * 1000 + (long) (Math.random() * 1000);
        }
    }


    public Parcel() {
    }

    public Parcel(Long id, Long trackingNumber, Address origin, Address destination, Double parcelWeight, String parcelType, ParcelStatus status, LocalDateTime expectedDeliveryDate, LocalDateTime createdAt, LocalDateTime updatedAt, String deliveryAgent) {
        this.id = id;
        this.trackingNumber = trackingNumber;
        this.origin = origin;
        this.destination = destination;
        this.parcelWeight = parcelWeight;
        this.parcelType = parcelType;
        this.status = status;
        this.expectedDeliveryDate = expectedDeliveryDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deliveryAgent = deliveryAgent;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(Long trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public Address getOrigin() {
        return origin;
    }

    public void setOrigin(Address origin) {
        this.origin = origin;
    }

    public Address getDestination() {
        return destination;
    }

    public void setDestination(Address destination) {
        this.destination = destination;
    }

    public Double getParcelWeight() {
        return parcelWeight;
    }

    public void setParcelWeight(Double parcelWeight) {
        this.parcelWeight = parcelWeight;
    }

    public String getParcelType() {
        return parcelType;
    }

    public void setParcelType(String parcelType) {
        this.parcelType = parcelType;
    }

    public ParcelStatus getStatus() {
        return status;
    }

    public void setStatus(ParcelStatus status) {
        this.status = status;
    }

    public LocalDateTime getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }

    public void setExpectedDeliveryDate(LocalDateTime expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getDeliveryAgent() {
        return deliveryAgent;
    }

    public void setDeliveryAgent(String deliveryAgent) {
        this.deliveryAgent = deliveryAgent;
    }
}
