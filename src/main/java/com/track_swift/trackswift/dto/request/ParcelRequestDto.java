package com.track_swift.trackswift.dto.request;

import com.track_swift.trackswift.entity.Address;

public class ParcelRequestDto {
    private Address origin;
    private Address destination;
    private Double parcelWeight;
    private String parcelType;

    public ParcelRequestDto(Address destination, Address origin, Double parcelWeight, String parcelType) {
        this.destination = destination;
        this.origin = origin;
        this.parcelWeight = parcelWeight;
        this.parcelType = parcelType;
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
}
