package SMMS.BankProject.responses;

import SMMS.BankProject.entities.AccountType;
import SMMS.BankProject.entities.TransactionType;
import jakarta.transaction.Transaction;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DepositResponse {

    private Long transactionId;
    private Long accountNumber;
    private double depositAmount;
    private double accountBalance;
    private AccountType accountType;
    private TransactionType transactionType;

}
