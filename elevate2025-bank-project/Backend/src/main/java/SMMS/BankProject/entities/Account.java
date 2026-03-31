package SMMS.BankProject.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "accounts", schema = "bank")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String accountName;
    //private Long accountNumber;
    private double balance;

    private final String routingNumber = "123456789";

    @Enumerated(EnumType.STRING)
    private IsActive active;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", user=" + user +
                ", accountName='" + accountName + '\'' +
                ", routingNumber='" + routingNumber + '\'' +
                ", balance=" + balance +
                ", isActive=" + active +
                ", type=" + type +
                '}';
    }
}
