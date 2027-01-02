package com.track_swift.trackswift.controller;

import com.track_swift.trackswift.dto.request.ParcelRequestDto;
import com.track_swift.trackswift.dto.response.ParcelResponseDto;
import com.track_swift.trackswift.service.ParcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ParcelController {
    private ParcelService parcelService;

    @Autowired
    public ParcelController(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    @GetMapping("/parcels")
    public ResponseEntity<List<ParcelResponseDto>>getParcels(){
        List<ParcelResponseDto> parcelResponseDto = parcelService.getParcels();
        return new ResponseEntity<>(parcelResponseDto,HttpStatus.OK);
    }

    @GetMapping("/parcels/retrieve/{id}")
    public ResponseEntity<ParcelResponseDto> getParcel(@PathVariable Long id){
        ParcelResponseDto parcelResponseDto = parcelService.getParcel(id);
        return new ResponseEntity<>(parcelResponseDto,HttpStatus.OK);
    }

    @PostMapping("/parcels")
    public ResponseEntity<ParcelResponseDto> addParcel(@RequestBody ParcelRequestDto parcelRequestDto){
        ParcelResponseDto parcelResponseDto = parcelService.addParcel(parcelRequestDto);
        return new ResponseEntity<>(parcelResponseDto,HttpStatus.CREATED);
//        return ResponseEntity.status(HttpStatus.CREATED).body(parcelResponseDto);
    }

    @PutMapping("/parcels/update/{id}")
    public ResponseEntity<ParcelResponseDto> updateParcel(@PathVariable Long id, @RequestBody ParcelRequestDto parcelRequestDto){
        ParcelResponseDto parcelResponseDto = parcelService.updateParcel(id,parcelRequestDto);
        return new ResponseEntity<>(parcelResponseDto,HttpStatus.OK);
    }

    @DeleteMapping("/parcels/delete/{id}")
    public ResponseEntity<Void> deleteParcel(@PathVariable Long id){
        parcelService.deleteParcel(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
