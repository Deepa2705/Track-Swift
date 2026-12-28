package com.track_swift.trackswift.mapper;

import com.track_swift.trackswift.dto.request.AddressRequestDTO;
import com.track_swift.trackswift.dto.response.AddressResponseDTO;
import com.track_swift.trackswift.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {
    public Address toEntity(AddressRequestDTO addressRequestDTO){
        Address address = new Address();

        address.setStreet(addressRequestDTO.getStreet());
        address.setCity(addressRequestDTO.getCity());
        address.setState(addressRequestDTO.getState());
        address.setPinCode(addressRequestDTO.getPinCode());
        address.setCountry(addressRequestDTO.getCountry());
        return address;
    }

    public AddressResponseDTO toResponseDTO(Address address){
        AddressResponseDTO addressResponseDTO = new AddressResponseDTO(address.getId(),address.getStreet(), address.getCity(), address.getState(), address.getPinCode(), address.getCountry());

        return addressResponseDTO;
    }
}
