package SMMS.BankProject.responses;

import SMMS.BankProject.entities.AccountType;
import SMMS.BankProject.entities.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferResponse {

    private Long transactionId;
    private Long fromAccountNumber;
    private Long toAccountNumber;
    private double transferAmount;
    private double accountBalance;
    private AccountType accountType;
    private TransactionType transactionType;

}
