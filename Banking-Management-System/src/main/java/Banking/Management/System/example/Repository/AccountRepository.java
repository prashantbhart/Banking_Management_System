package Banking.Management.System.example.Repository;

import Banking.Management.System.example.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
