package SMMS.BankProject.responses;

import SMMS.BankProject.entities.AccountType;
import SMMS.BankProject.entities.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawResponse {

    private Long transactionId;
    private Long accountNumber;
    private double withdrawAmount;
    private double accountBalance;
    private AccountType accountType;
    private TransactionType transactionType;

}

