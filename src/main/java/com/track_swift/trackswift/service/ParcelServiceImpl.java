package com.track_swift.trackswift.service;

import com.track_swift.trackswift.dto.request.ParcelRequestDto;
import com.track_swift.trackswift.dto.response.ParcelResponseDto;
import com.track_swift.trackswift.entity.Parcel;
import com.track_swift.trackswift.exception.ResourceNotFoundException;
import com.track_swift.trackswift.mapper.AddressMapper;
import com.track_swift.trackswift.mapper.ParcelMapper;
import com.track_swift.trackswift.repository.ParcelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParcelServiceImpl implements ParcelService{
    private ParcelRepository parcelRepository;
    private ParcelMapper parcelMapper;

    public ParcelServiceImpl(ParcelRepository parcelRepository, ParcelMapper parcelMapper) {
        this.parcelRepository = parcelRepository;
        this.parcelMapper = parcelMapper;
    }

    @Override
    public List<ParcelResponseDto> getParcels() {
        return parcelRepository.findAll().stream().map(parcelMapper::toResponseDTO).toList();
    }

    @Override
    public ParcelResponseDto getParcel(Long id) {
        Parcel parcel = parcelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Parcel Not Found with the id: " + id));
        return parcelMapper.toResponseDTO(parcel);
    }

    @Override
    public ParcelResponseDto addParcel(ParcelRequestDto parcelRequestDto) {
        Parcel parcel = parcelMapper.toEntity(parcelRequestDto);
        Parcel savedParcel = parcelRepository.save(parcel);
        return parcelMapper.toResponseDTO(savedParcel);
    }

    @Override
    public void deleteParcel(Long id) {
        if(!parcelRepository.existsById(id)){
            throw new ResourceNotFoundException("Parcel Not Found with the id: " + id);
        }
        parcelRepository.deleteById(id);
    }

    @Override
    public ParcelResponseDto updateParcel(Long id, ParcelRequestDto parcelRequestDto) {

        Parcel existingParcel = parcelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Parcel Not Found with the id: " + id));

        parcelMapper.updateEntity(existingParcel, parcelRequestDto);

        existingParcel.setUpdatedAt(LocalDateTime.now());

        Parcel savedParcel = parcelRepository.save(existingParcel);

        return parcelMapper.toResponseDTO(savedParcel);
    }
}
