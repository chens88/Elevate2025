package SMMS.BankProject.services;

import SMMS.BankProject.entities.Account;
import SMMS.BankProject.entities.Transaction;
import SMMS.BankProject.entities.TransactionType;
import SMMS.BankProject.repositories.AccountJPARepository;
import SMMS.BankProject.repositories.TransactionJPARepository;
import SMMS.BankProject.requests.DepositRequest;
import SMMS.BankProject.requests.TransferRequest;
import SMMS.BankProject.requests.WithdrawRequest;
import SMMS.BankProject.responses.DepositResponse;
import SMMS.BankProject.responses.AccountTransactionResponse;
import SMMS.BankProject.responses.TransferResponse;
import SMMS.BankProject.responses.WithdrawResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.*;



@Service
@Transactional
public class TransactionServices  implements TransactionService {


    private final TransactionJPARepository transactionJPARepository;
    private final AccountJPARepository accountJPARepository;

    public TransactionServices(TransactionJPARepository transactionJPARepository, AccountJPARepository accountJPARepository) {
        this.transactionJPARepository = transactionJPARepository;
        this.accountJPARepository = accountJPARepository;
    }


    public List<AccountTransactionResponse> retrieveAccountTransactions(Long accountNumber) {
        List<Transaction> allAccountTransactions = transactionJPARepository.findAllByAccountId(accountNumber);
        if (allAccountTransactions.isEmpty()) {
            throw new RuntimeException("No transactions found for account " + accountNumber);
        }
        List<AccountTransactionResponse> listOfTransactions = new ArrayList<>();
        for (Transaction t : allAccountTransactions) {
            listOfTransactions.add(new AccountTransactionResponse(
                    t.getAccount().getId(),
                    t.getLocalDateTime(),
                    t.getAmount(),
                    t.getType()
            ));
        }
        return listOfTransactions;
    }


    @Override
    public WithdrawResponse withdraw (WithdrawRequest dto){
            Optional<Account> findAccount = accountJPARepository.findById(dto.getAccountNumber());
            if (findAccount.isEmpty())
                throw new RuntimeException("Account not found");

            if (dto.getAmount() <= 0) {
                throw new RuntimeException("Cant withdraw 0 or less");
            } else if (findAccount.get().getBalance() - dto.getAmount() < 0) {
                throw new RuntimeException("Insufficient funds");

            } else {
                findAccount.get().setBalance(findAccount.get().getBalance() - dto.getAmount());
            }

            Transaction saveTransaction = new Transaction();
            saveTransaction.setAccount(findAccount.get());
            saveTransaction.setAmount(dto.getAmount());
            saveTransaction.setType(TransactionType.WITHDRAW);
            Transaction saved = transactionJPARepository.save(saveTransaction);

            return new WithdrawResponse(
                    saved.getId(),
                    saved.getAccount().getId(),
                    saved.getAmount(),
                    saved.getAccount().getBalance(),
                    saved.getAccount().getType(),
                    saved.getType()
            );

        }


        @Override
        public DepositResponse deposit (DepositRequest dto){
            Optional<Account> account = accountJPARepository.findById(dto.getAccountNumber());
            if (account.isEmpty())
                throw new RuntimeException("Account Not Found");

            if (dto.getDepositAmount() <= 0) {
                throw new RuntimeException("Invalid Deposit Amount");
            }
            account.get().setBalance(account.get().getBalance() + dto.getDepositAmount());


            Transaction saveTransaction = new Transaction();
            saveTransaction.setAccount(account.get());
            saveTransaction.setAmount(dto.getDepositAmount());
            saveTransaction.setType(TransactionType.DEPOSIT);
            Transaction saved = transactionJPARepository.save(saveTransaction);

            return new DepositResponse(
                    saved.getId(),
                    saved.getAccount().getId(),
                    saved.getAmount(),
                    saved.getAccount().getBalance(),
                    saved.getAccount().getType(),
                    saved.getType()
            );
        }


    @Override
    public TransferResponse transfer (TransferRequest dto){
            Optional<Account> transferSender = accountJPARepository.findByIdAndRoutingNumber(dto.getFromAccountNumber(), dto.getFromAccountRoutingCode());
            Optional<Account> transferReceiver = accountJPARepository.findByIdAndRoutingNumber(dto.getToAccountNumber(), dto.getToAccountRoutingCode());

            if (transferSender.isEmpty()) {
                throw new RuntimeException("There is no sender account");
            }

            if (transferReceiver.isEmpty()) {
                throw new RuntimeException("There is no receiver account");
            }

            if (transferSender.get().getBalance() < dto.getAmount()) {
                throw new RuntimeException("Please enter a valid amount");
            }

            transferSender.get().setBalance(transferSender.get().getBalance() - dto.getAmount());
            transferReceiver.get().setBalance(transferReceiver.get().getBalance() + dto.getAmount());

            Transaction transactionFromAccount = new Transaction();
            transactionFromAccount.setAccount(transferSender.get());
            transactionFromAccount.setAmount(dto.getAmount());
            transactionFromAccount.setType(TransactionType.TRANSFER);
            transactionJPARepository.save(transactionFromAccount);

            Transaction transactionToAccount = new Transaction();
            transactionToAccount.setAccount(transferReceiver.get());
            transactionToAccount.setAmount(dto.getAmount());
            transactionToAccount.setType(TransactionType.TRANSFER);
            transactionJPARepository.save(transactionToAccount);

            return new TransferResponse(
                    transactionFromAccount.getId(),
                    transactionFromAccount.getAccount().getId(),
                    transactionToAccount.getAccount().getId(),
                    transactionFromAccount.getAmount(),
                    transactionFromAccount.getAccount().getBalance(),
                    transactionFromAccount.getAccount().getType(),
                    transactionFromAccount.getType()
            );
        }

    }
