package Banking.Management.System.example.Controller;

import Banking.Management.System.example.Entity.Account;
import Banking.Management.System.example.Service.ServiceAccount;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/account")
public class AccountController {
    private final ServiceAccount serviceAccount;

    // CREATE
    @PostMapping("/{userId}")
    public Account createAccount(@RequestBody Account account, @PathVariable Long userId) {
        return serviceAccount.createAccount(account, userId);
    }

    // READ ALL
    @GetMapping
    public List<Account> getAllAccounts() {
        return serviceAccount.getAllAccounts();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return serviceAccount.getAccountById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @RequestBody Account account) {
        return serviceAccount.updateAccount(id, account);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {
        serviceAccount.deleteAccount(id);
        return "Account deleted with id " + id;
    }

}
