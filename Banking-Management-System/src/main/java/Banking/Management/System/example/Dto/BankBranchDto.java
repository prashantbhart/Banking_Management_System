package Banking.Management.System.example.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BankBranchDto {

    private String branchName;
    private String city;
    private String state;
}