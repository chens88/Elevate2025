package SMMS.BankProject.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransferRequest {

    private double amount;
    private Long toAccountNumber;
    private String toAccountRoutingCode;
    private Long fromAccountNumber;
    private String fromAccountRoutingCode;

}
