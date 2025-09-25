package Banking.Management.System.example.Service;

import Banking.Management.System.example.Entity.Account;
import Banking.Management.System.example.Entity.User;
import Banking.Management.System.example.Repository.AccountRepository;
import Banking.Management.System.example.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class ServiceAccountImpl implements ServiceAccount{

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Override
    public Account createAccount(Account account, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        // Generate random 12-digit account number if not provided
        if (account.getAccountNumber() == null) {
            long generatedNumber = 1_000_000_000_000L + new Random().nextLong(9_000_000_000_000L);
            account.setAccountNumber(generatedNumber);
        }

        account.setUser(user);
        return accountRepository.save(account);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id " + id));
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        Account existing = getAccountById(id);
        // update fields
        existing.setAccountType(account.getAccountType());
        existing.setAccountNumber(account.getAccountNumber());

        return accountRepository.save(existing);
    }

    @Override
    public void deleteAccount(Long id) {
        Account account = getAccountById(id);
        accountRepository.delete(account);
    }
}
