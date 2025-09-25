package Banking.Management.System.example.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {

    private Long id;
    private Long accountNumber;
    private String accountType;

    private Long user;       // Reference to User
    private Long branch;
}
