package Banking.Management.System.example.Dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserDto {
    private String name;
    private Long number;


    private List<AddressDto> addresses;
    private List<AccountDto> accounts;


//    private List<AddressDto> addresses; // nested DTO instead of entity
}
