package Banking.Management.System.example.Service;

import Banking.Management.System.example.Dto.AddressDto;

import java.util.List;

public interface ServiceAddress {

    AddressDto createAddress(AddressDto addressDto, Long userId);

    List<AddressDto> getAllAddresses();

    AddressDto getAddressById(Long id);

    AddressDto updateAddress(Long id, AddressDto addressDto);

    void deleteAddress(Long id);
}
