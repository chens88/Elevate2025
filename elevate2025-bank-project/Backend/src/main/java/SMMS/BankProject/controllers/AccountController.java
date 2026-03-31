package SMMS.BankProject.controllers;
import SMMS.BankProject.requests.*;
import SMMS.BankProject.responses.AccountInfoResponse;
import SMMS.BankProject.entities.User;
import SMMS.BankProject.responses.LoginResponse;
import SMMS.BankProject.responses.NewAccountResponse;
import SMMS.BankProject.responses.UserResponse;
import SMMS.BankProject.services.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
@CrossOrigin(origins = "http://localhost:4200")
public class  AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> createUser(@RequestBody NewUserRequest dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createUser(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest dto) {
        return ResponseEntity.ok(accountService.loginUser(dto));
    }

    @PostMapping("/newaccount")
    public ResponseEntity<NewAccountResponse> createAccount(@RequestBody NewAccountRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.newAccount(dto));
    }

    @GetMapping("/useraccounts/{id}")
    public ResponseEntity<List<AccountInfoResponse>> getUserAccounts(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.findAccountsFromUser(id));
    }

    @GetMapping("/accountinfo/{id}")
    public ResponseEntity<AccountInfoResponse> getAccountInfo(@PathVariable Long id, AccountInfoRequest dto){
        dto.setAccountNumber(id);
        return ResponseEntity.ok(accountService.viewAccInfo(dto));
    }

    @PostMapping("/closeaccount")
    public ResponseEntity<Double> closeAccount(@RequestBody CloseAccountRequest dto) {
        double refund = accountService.closeAccount(dto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(refund);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleInvalidAccount(RuntimeException ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

}

