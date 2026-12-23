package com.track_swift.trackswift.dto.response;

import com.track_swift.trackswift.entity.Address;
import com.track_swift.trackswift.enums.ParcelStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDateTime;

public class ParcelResponseDto {
    private Long id;
    private Long trackingNumber;
    private AddressResponseDTO origin;
    private AddressResponseDTO destination;
    private Double parcelWeight;
    private String parcelType;

    @Enumerated(EnumType.STRING)
    private ParcelStatus status;

    private LocalDateTime  expectedDeliveryDate;
    private LocalDateTime  createdAt;
    private LocalDateTime updatedAt;

    public ParcelResponseDto(Long id, Long trackingNumber, AddressResponseDTO origin, AddressResponseDTO destination, Double parcelWeight, String parcelType, ParcelStatus status, LocalDateTime expectedDeliveryDate, LocalDateTime createdAt, LocalDateTime updatedAt) {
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

    public AddressResponseDTO getOrigin() {
        return origin;
    }

    public void setOrigin(AddressResponseDTO origin) {
        this.origin = origin;
    }

    public AddressResponseDTO getDestination() {
        return destination;
    }

    public void setDestination(AddressResponseDTO destination) {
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
}
