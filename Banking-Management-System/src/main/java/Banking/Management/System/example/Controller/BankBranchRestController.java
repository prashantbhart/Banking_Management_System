package Banking.Management.System.example.Controller;

import Banking.Management.System.example.Dto.BankBranchDto;
import Banking.Management.System.example.Service.ServiceBankBranch;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/branch")
public class BankBranchRestController {
    private final ServiceBankBranch serviceBankBranch;
    private final ModelMapper modelMapper;

    @PostMapping
    public BankBranchDto createBranch(@RequestBody BankBranchDto bankBranchDto) {
        return serviceBankBranch.createBranch(bankBranchDto);
    }

    @GetMapping
    public List<BankBranchDto> getAllBranches() {
        return serviceBankBranch.getAllBranches();
    }

    @GetMapping("/{id}")
    public BankBranchDto getBranchById(@PathVariable Long id) {
        return serviceBankBranch.getBranchById(id);
    }

    @PutMapping("/{id}")
    public BankBranchDto updateBranch(@PathVariable Long id, @RequestBody BankBranchDto bankBranchDto) {
        return serviceBankBranch.updateBranch(id, bankBranchDto);
    }

    @DeleteMapping("/{id}")
    public String deleteBranch(@PathVariable Long id) {
        serviceBankBranch.deleteBranch(id);
        return "Branch deleted with id " + id;
    }
}
