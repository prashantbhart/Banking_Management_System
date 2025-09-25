package Banking.Management.System.example.Service;

import Banking.Management.System.example.Dto.BankBranchDto;

import java.util.List;

public interface ServiceBankBranch {

    BankBranchDto createBranch(BankBranchDto bankBranchDto);

    List<BankBranchDto> getAllBranches();

    BankBranchDto getBranchById(Long id);

    BankBranchDto updateBranch(Long id, BankBranchDto bankBranchDto);

    void deleteBranch(Long id);
}
