package Banking.Management.System.example.Service;

import Banking.Management.System.example.Entity.Account;

import java.util.List;

public interface ServiceAccount {
    Account createAccount(Account account, Long userId);

    List<Account> getAllAccounts();

    Account getAccountById(Long id);

    Account updateAccount(Long id, Account account);

    void deleteAccount(Long id);
}
