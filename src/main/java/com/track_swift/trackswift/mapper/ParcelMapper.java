package com.track_swift.trackswift.mapper;

import com.track_swift.trackswift.dto.request.ParcelRequestDto;
import com.track_swift.trackswift.dto.response.ParcelResponseDto;
import com.track_swift.trackswift.entity.Parcel;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

public class ParcelMapper {
    AddressMapper addressMapper;

    @Autowired
    public ParcelMapper(AddressMapper addressMapper) {
        this.addressMapper = addressMapper;
    }

    public Parcel toEntity(ParcelRequestDto parcelRequestDto) {
        Parcel parcel=new Parcel();

        parcel.setOrigin(addressMapper.toEntity(parcelRequestDto.getOrigin()));
        parcel.setDestination(addressMapper.toEntity(parcelRequestDto.getDestination()));
        parcel.setParcelWeight(parcelRequestDto.getParcelWeight());
        parcel.setParcelType(parcelRequestDto.getParcelType());
        parcel.setTrackingNumber(1L); // as of now having as 1
        parcel.setCreatedAt(LocalDateTime.now());
        LocalDateTime today = LocalDateTime.now();
        LocalDateTime expectedDate = today.plusDays(10);
        parcel.setExpectedDeliveryDate(expectedDate);
        parcel.setUpdatedAt(LocalDateTime.now());

        return parcel;
    }

    public ParcelResponseDto toResponseDTO(Parcel parcel) {
        ParcelResponseDto parcelResponseDto = new ParcelResponseDto(parcel.getId(),parcel.getTrackingNumber(),addressMapper.toResponseDTO(parcel.getOrigin()),addressMapper.toResponseDTO(parcel.getDestination()),parcel.getParcelWeight(), parcel.getParcelType(), parcel.getStatus(),parcel.getExpectedDeliveryDate(), parcel.getCreatedAt(), parcel.getUpdatedAt());
        return parcelResponseDto;
    }
}
