package SMMS.BankProject.services;

import SMMS.BankProject.requests.*;
import SMMS.BankProject.entities.User;
import SMMS.BankProject.responses.AccountInfoResponse;
import SMMS.BankProject.responses.LoginResponse;
import SMMS.BankProject.responses.NewAccountResponse;
import SMMS.BankProject.responses.UserResponse;

import java.util.List;
import java.util.Optional;


public interface AccountService {

    User createUser(NewUserRequest dto);
    LoginResponse loginUser(LoginRequest dto);
    double closeAccount(CloseAccountRequest dto);
    AccountInfoResponse viewAccInfo(AccountInfoRequest dto);
    NewAccountResponse newAccount(NewAccountRequest dto);
    List<AccountInfoResponse> findAccountsFromUser(Long id);
}
