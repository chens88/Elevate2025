package SMMS.BankProject.requests;

import SMMS.BankProject.entities.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class NewAccountRequest {

    private String userName;
    private String accountName;
    private double balance;
    private AccountType type;

}
