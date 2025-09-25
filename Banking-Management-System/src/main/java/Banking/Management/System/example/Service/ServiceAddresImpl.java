package Banking.Management.System.example.Service;

import Banking.Management.System.example.Dto.AddressDto;
import Banking.Management.System.example.Entity.Address;
import Banking.Management.System.example.Entity.User;
import Banking.Management.System.example.Repository.AddressRepository;
import Banking.Management.System.example.Repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceAddresImpl implements ServiceAddress{
     private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public AddressDto createAddress(AddressDto addressDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        // Convert DTO → Entity
        Address address = modelMapper.map(addressDto, Address.class);
        address.setUser(user);

        Address saved = addressRepository.save(address);

        // Convert Entity → DTO
        return modelMapper.map(saved, AddressDto.class);
    }

    @Override
    public List<AddressDto> getAllAddresses() {
        return addressRepository.findAll()
                .stream()
                .map(addr -> modelMapper.map(addr, AddressDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public AddressDto getAddressById(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id " + id));
        return modelMapper.map(address, AddressDto.class);
    }

    @Override
    public AddressDto updateAddress(Long id, AddressDto addressDto) {
        Address existing = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id " + id));

        existing.setCity(addressDto.getCity());
        existing.setDistrict(addressDto.getDistrict());
        existing.setState(addressDto.getState());
        existing.setPincode(addressDto.getPincode());

        Address updated = addressRepository.save(existing);
        return modelMapper.map(updated, AddressDto.class);
    }

    @Override
    public void deleteAddress(Long id) {
        addressRepository.deleteById(id);
    }
}
