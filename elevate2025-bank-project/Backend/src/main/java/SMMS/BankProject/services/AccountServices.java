package SMMS.BankProject.services;


import SMMS.BankProject.requests.*;
import SMMS.BankProject.entities.*;
import SMMS.BankProject.repositories.AccountJPARepository;
import SMMS.BankProject.repositories.UserJPARepository;
import SMMS.BankProject.responses.AccountInfoResponse;
import SMMS.BankProject.responses.LoginResponse;
import SMMS.BankProject.responses.NewAccountResponse;
import SMMS.BankProject.responses.UserResponse;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static SMMS.BankProject.entities.IsActive.NO;


@Service
@Transactional
public class AccountServices implements AccountService {
    ModelMapper mapper = new ModelMapper();

    private final AccountJPARepository accountJpaRepository;
    private final UserJPARepository userJpaRepository;

    public AccountServices(AccountJPARepository accountJPARepository, UserJPARepository userJpaRepository) {
        this.accountJpaRepository = accountJPARepository;
        this.userJpaRepository = userJpaRepository;
    }


    @Override
    public User createUser(NewUserRequest dto) {

        Optional<User> findUserName = userJpaRepository.findByUserName(dto.getUserName());
        if (findUserName.isPresent())
            throw new RuntimeException("Username is taken. Try a different one. ");

        User user = new User();
        user.setUserName(dto.getUserName());
        user.setPassword(dto.getPassword());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        return userJpaRepository.save(user);
    }

    @Override
    public LoginResponse loginUser(LoginRequest dto) {
        User user = userJpaRepository.findActiveUserByUserName(dto.getUserName());

        if (user == null) {
            throw new RuntimeException("Invalid Username");
        }

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        List<Account> accounts = accountJpaRepository.findByUser(user);

        if (accounts.isEmpty()) {
            throw new RuntimeException("No account found for user");
        }

        Account account = accounts.getFirst();

        return new LoginResponse(
                user.getId(),
                user.getUserName(),
                account.getId()
        );
    }



    @Override
    public NewAccountResponse newAccount(NewAccountRequest dto) {

        Optional<User> getUser = userJpaRepository.findByUserName((dto.getUserName()));
        if (getUser.isEmpty())
            throw new RuntimeException("User Doesn't Exist");

        Account newAccount = new Account();
        newAccount.setUser(getUser.get());
        newAccount.setAccountName(dto.getAccountName());
        newAccount.setBalance(dto.getBalance());
        newAccount.setType(dto.getType());
        newAccount.setActive(IsActive.YES);

        Account saved = accountJpaRepository.save(newAccount);

        return new NewAccountResponse(
                saved.getAccountName(),
                saved.getBalance(),
                saved.getType(),
                new ArrayList<>()
        );
    }


    @Override
    public List<AccountInfoResponse> findAccountsFromUser(Long id) {
        List<AccountInfoResponse> accounts = accountJpaRepository.findAll().stream().filter(
                a -> a.getUser().getId().equals(id)
        ).map(a -> new AccountInfoResponse(
                a.getAccountName(),
                a.getId(),
                a.getRoutingNumber(),
                a.getBalance(),
                a.getType()
        )).toList();
        return accounts;
    }


    @Override
    public AccountInfoResponse viewAccInfo(AccountInfoRequest dto){
        Optional<Account> userAcc = accountJpaRepository.findById(dto.getAccountNumber());
        if(userAcc.isEmpty())
            throw new RuntimeException("Account cannot be found. ");

        AccountInfoResponse result = new AccountInfoResponse();
        result.setAccountName(userAcc.get().getAccountName());
        result.setAccountNumber(userAcc.get().getId());
        result.setRoutingNumber(userAcc.get().getRoutingNumber());
        result.setBalance(userAcc.get().getBalance());
        result.setType(userAcc.get().getType());
        return result;
    }


    @Override
    public double closeAccount(CloseAccountRequest dto) {
        Optional<Account> getAccount = accountJpaRepository.findById(dto.getAccountNumber());
        if (getAccount.isEmpty())
            throw new RuntimeException("User Doesn't Exist");

        double refund = getAccount.get().getBalance();

        if (refund >= 0) {
            getAccount.get().setBalance(0);
        }

        getAccount.get().setActive(NO);
        return refund;
    }

}

