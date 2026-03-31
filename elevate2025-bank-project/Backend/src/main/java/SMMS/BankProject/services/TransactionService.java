package SMMS.BankProject.services;


import SMMS.BankProject.requests.DepositRequest;
import SMMS.BankProject.responses.AccountTransactionResponse;
import SMMS.BankProject.responses.DepositResponse;
import SMMS.BankProject.requests.AccountTransactionRequest;
import SMMS.BankProject.requests.WithdrawRequest;
import SMMS.BankProject.requests.TransferRequest;
import SMMS.BankProject.responses.TransferResponse;
import SMMS.BankProject.responses.WithdrawResponse;

import java.util.List;

public interface TransactionService {

    DepositResponse deposit(DepositRequest dto);
    TransferResponse transfer(TransferRequest dto);
    WithdrawResponse withdraw(WithdrawRequest dto);
    List<AccountTransactionResponse> retrieveAccountTransactions(Long accountNumber);

}
