
package SMMS.BankProject.repositories;
import SMMS.BankProject.entities.Account;
import SMMS.BankProject.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface TransactionJPARepository extends JpaRepository<Transaction, Long>{

    @Query("SELECT t FROM Transaction t WHERE t.account.id = :accountNumber")
    List<Transaction> findAllByAccountId(@Param("accountNumber") Long accountNumber);
}

