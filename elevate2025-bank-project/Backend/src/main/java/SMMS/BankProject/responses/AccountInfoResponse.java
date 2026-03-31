package SMMS.BankProject.responses;

import SMMS.BankProject.entities.Account;
import SMMS.BankProject.entities.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountInfoResponse {

    private String accountName;
    private Long accountNumber;
    private String routingNumber;
    private double balance;
    private AccountType type;

}
