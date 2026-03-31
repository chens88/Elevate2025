package SMMS.BankProject.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor

@Table(name = "transactions", schema = "bank")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
    private double amount;
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private LocalDateTime localDateTime;

    @PrePersist
    public void prePersist() {
        this.localDateTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", account=" + account +
                ", amount=" + amount +
                ", type=" + type +
                ", localDateTime=" + localDateTime +
                '}';
    }


}
