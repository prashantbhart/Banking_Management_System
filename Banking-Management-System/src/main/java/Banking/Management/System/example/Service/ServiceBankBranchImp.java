package Banking.Management.System.example.Service;

import Banking.Management.System.example.Dto.BankBranchDto;
import Banking.Management.System.example.Entity.BankBranch;
import Banking.Management.System.example.Repository.BankBrachRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceBankBranchImp implements ServiceBankBranch {
    private final BankBrachRepository bankBrachRepository;
    private final ModelMapper modelMapper;

    @Override
    public BankBranchDto createBranch(BankBranchDto bankBranchDto) {
        BankBranch branch = modelMapper.map(bankBranchDto, BankBranch.class);
        BankBranch saved = bankBrachRepository.save(branch);
        return modelMapper.map(saved, BankBranchDto.class);
    }

    @Override
    public List<BankBranchDto> getAllBranches() {
        return bankBrachRepository.findAll()
                .stream()
                .map(branch -> modelMapper.map(branch, BankBranchDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public BankBranchDto getBranchById(Long id) {
        BankBranch branch = bankBrachRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found with id " + id));
        return modelMapper.map(branch, BankBranchDto.class);
    }

    @Override
    public BankBranchDto updateBranch(Long id, BankBranchDto bankBranchDto) {
        BankBranch existing = bankBrachRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found with id " + id));

        existing.setBranchName(bankBranchDto.getBranchName());
        existing.setBranchName(bankBranchDto.getBranchName());
        existing.setCity(bankBranchDto.getCity());
        existing.setState(bankBranchDto.getState());


        BankBranch updated = bankBrachRepository.save(existing);
        return modelMapper.map(updated, BankBranchDto.class);
    }

    @Override
    public void deleteBranch(Long id) {
        bankBrachRepository.deleteById(id);
    }
}
