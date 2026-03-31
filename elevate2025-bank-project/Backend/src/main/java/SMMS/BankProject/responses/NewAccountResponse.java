package SMMS.BankProject.responses;

import SMMS.BankProject.entities.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NewAccountResponse  {

    private String accountName;
    private double balance;
    private AccountType type;
    private List<AccountTransactionResponse> transactions = new ArrayList<>();

}
