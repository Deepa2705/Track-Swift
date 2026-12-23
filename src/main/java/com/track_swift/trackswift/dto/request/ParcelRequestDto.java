package com.track_swift.trackswift.dto.request;

import com.track_swift.trackswift.entity.Address;

public class ParcelRequestDto {
    private AddressRequestDTO origin;
    private AddressRequestDTO destination;
    private Double parcelWeight;
    private String parcelType;

    public ParcelRequestDto(AddressRequestDTO destination, AddressRequestDTO origin, Double parcelWeight, String parcelType) {
        this.destination = destination;
        this.origin = origin;
        this.parcelWeight = parcelWeight;
        this.parcelType = parcelType;
    }

    public AddressRequestDTO getOrigin() {
        return origin;
    }

    public void setOrigin(AddressRequestDTO origin) {
        this.origin = origin;
    }

    public AddressRequestDTO getDestination() {
        return destination;
    }

    public void setDestination(AddressRequestDTO destination) {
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
