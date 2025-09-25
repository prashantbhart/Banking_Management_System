package Banking.Management.System.example.Controller;

import Banking.Management.System.example.Dto.AddressDto;
import Banking.Management.System.example.Service.ServiceAddress;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/address")
public class AddressController {
    private final ServiceAddress serviceAddress;


    @PostMapping("/{userId}")
    public AddressDto createAddress(@RequestBody AddressDto addressDto, @PathVariable Long userId) {
        return serviceAddress.createAddress(addressDto, userId);
    }

    @GetMapping
    public List<AddressDto> getAllAddresses() {
        return serviceAddress.getAllAddresses();
    }

    @GetMapping("/{id}")
    public AddressDto getAddressById(@PathVariable Long id) {
        return serviceAddress.getAddressById(id);
    }

    @PutMapping("/{id}")
    public AddressDto updateAddress(@PathVariable Long id, @RequestBody AddressDto addressDto) {
        return serviceAddress.updateAddress(id, addressDto);
    }

    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable Long id) {
        serviceAddress.deleteAddress(id);
        return "Address deleted with id " + id;
    }
}
