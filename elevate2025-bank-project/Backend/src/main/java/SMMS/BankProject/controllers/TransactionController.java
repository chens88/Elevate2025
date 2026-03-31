package SMMS.BankProject.controllers;

import SMMS.BankProject.requests.TransferRequest;
import SMMS.BankProject.responses.AccountTransactionResponse;
import SMMS.BankProject.requests.DepositRequest;
import SMMS.BankProject.responses.DepositResponse;
import SMMS.BankProject.requests.WithdrawRequest;
import SMMS.BankProject.services.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;

import java.util.List;

@RestController
@RequestMapping("/account")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/transactions/{accountNumber}")
    public List<AccountTransactionResponse> allTransactions(@PathVariable Long accountNumber){
        return transactionService.retrieveAccountTransactions(accountNumber);
    }

    @PostMapping("/deposit")
    public ResponseEntity<DepositResponse> depositToAccount(@RequestBody DepositRequest dto){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(transactionService.deposit(dto));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<SMMS.BankProject.responses.WithdrawResponse> withdrawFromAcct(@RequestBody WithdrawRequest wdto){
        return ResponseEntity.ok(transactionService.withdraw(wdto));
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler( produces = MediaType.TEXT_PLAIN_VALUE )
    public String handleException3Text(RuntimeException ex) {
        return ex.getMessage();
    }

    @PostMapping("/transfer")
    public ResponseEntity<SMMS.BankProject.responses.TransferResponse> transferAccounts(@RequestBody TransferRequest tdto){
        SMMS.BankProject.responses.TransferResponse response = transactionService.transfer(tdto);
        return new ResponseEntity<SMMS.BankProject.responses.TransferResponse>(response, HttpStatus.CREATED);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleAllExceptions(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

}
