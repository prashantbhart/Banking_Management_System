package Banking.Management.System.example.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Random;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private Long accountNumber;

    private String accountType;

    // Relationship with User (Many accounts can belong to one User)
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;

    // Relationship with BankBranch (optional)
    @ManyToOne
    @JoinColumn(name = "branch_id")
    @JsonBackReference
    private BankBranch branch;

    @PrePersist
    public void generateAccountNumber() {
        if (this.accountNumber == null) {
            this.accountNumber = generateRandom12DigitNumber();
        }
    }

    private Long generateRandom12DigitNumber() {
        Random random = new Random();
        long min = 100000000000L; // smallest 12-digit number
        long max = 999999999999L; // largest 12-digit number
        return min + ((long) (random.nextDouble() * (max - min)));
    }
}
