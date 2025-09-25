package Banking.Management.System.example.Repository;

import Banking.Management.System.example.Entity.BankBranch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankBrachRepository extends JpaRepository<BankBranch,Long> {
}
