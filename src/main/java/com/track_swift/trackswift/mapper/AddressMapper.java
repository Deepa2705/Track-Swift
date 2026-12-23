package com.track_swift.trackswift.mapper;

import com.track_swift.trackswift.dto.request.AddressRequestDTO;
import com.track_swift.trackswift.dto.response.AddressResponseDTO;
import com.track_swift.trackswift.entity.Address;

public class AddressMapper {
    public Address toEntity(AddressRequestDTO addressRequestDTO){
        Address address = new Address();

        address.setStreet(addressRequestDTO.getStreet());
        address.setCity(addressRequestDTO.getCity());
        address.setState(addressRequestDTO.getState());
        address.setPinCode(addressRequestDTO.getPinCode());

        return address;
    }

    public AddressResponseDTO toResponseDTO(Address address){
        AddressResponseDTO addressResponseDTO = new AddressResponseDTO();

        addressResponseDTO.setId(1L); // just setting as 1 as of now
        addressResponseDTO.setStreet(address.getStreet());
        addressResponseDTO.setCity(address.getCity());
        addressResponseDTO.setState(address.getState());
        addressResponseDTO.setPinCode(address.getPinCode());

        return addressResponseDTO;
    }
}
