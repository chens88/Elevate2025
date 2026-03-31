package SMMS.BankProject.responses;

import SMMS.BankProject.entities.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountTransactionResponse {

    private Long accountNumber;
    private LocalDateTime localDateTime = LocalDateTime.now();
    private double amount;
    private TransactionType type;

}
