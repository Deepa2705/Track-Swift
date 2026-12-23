package com.track_swift.trackswift.service;

import com.track_swift.trackswift.dto.request.ParcelRequestDto;
import com.track_swift.trackswift.dto.response.ParcelResponseDto;
import com.track_swift.trackswift.entity.Parcel;
import com.track_swift.trackswift.repository.ParcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParcelServiceImpl implements ParcelService{
    private ParcelRepository parcelRepository;

    @Autowired
    public ParcelServiceImpl(ParcelRepository parcelRepository) {
        this.parcelRepository = parcelRepository;
    }

    @Override
    public List<ParcelResponseDto> getParcels() {
        return parcelRepository.findAll().stream().map(this::createParcelResponse).toList();
    }

    @Override
    public ParcelResponseDto getParcel(Long id) {
        Parcel parcel = parcelRepository.findById(id).orElseThrow(()->new RuntimeException("Parcel Not Found"));
        return createParcelResponse(parcel);
    }

    @Override
    public ParcelResponseDto addParcel(ParcelRequestDto parcelRequestDto) {
        Parcel parcel = createParcel(parcelRequestDto);
        Parcel savedParcel = parcelRepository.save(parcel);
        return createParcelResponse(savedParcel);
    }

    @Override
    public void deleteParcel(Long id) {
        parcelRepository.deleteById(id);
    }

    @Override
    public Parcel createParcel(ParcelRequestDto parcelRequestDto) {
        Parcel parcel=new Parcel();

        parcel.setOrigin(parcelRequestDto.getOrigin());
        parcel.setDestination(parcelRequestDto.getDestination());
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

    @Override
    public ParcelResponseDto createParcelResponse(Parcel parcel) {
        ParcelResponseDto parcelResponseDto = new ParcelResponseDto(parcel.getId(),parcel.getTrackingNumber(),parcel.getOrigin(),parcel.getDestination(),parcel.getParcelWeight(), parcel.getParcelType(), parcel.getStatus(),parcel.getExpectedDeliveryDate(), parcel.getCreatedAt(), parcel.getUpdatedAt());
        return parcelResponseDto;
    }

    @Override
    public ParcelResponseDto updateParcel(Long id, ParcelRequestDto parcelRequestDto) {
        Parcel existingParcel = parcelRepository.findById(id).orElseThrow(()->new RuntimeException("Parcel Not Found"));
        existingParcel.setOrigin(parcelRequestDto.getOrigin());
        existingParcel.setDestination(parcelRequestDto.getDestination());

        existingParcel.setParcelWeight(parcelRequestDto.getParcelWeight());
        existingParcel.setParcelType(parcelRequestDto.getParcelType());

        existingParcel.setUpdatedAt(LocalDateTime.now());

        Parcel savedParcel = parcelRepository.save(existingParcel);
        return createParcelResponse(savedParcel);
    }
}
