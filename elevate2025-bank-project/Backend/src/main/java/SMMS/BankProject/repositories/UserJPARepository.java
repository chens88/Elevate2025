package SMMS.BankProject.repositories;

import SMMS.BankProject.entities.Account;
import SMMS.BankProject.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserJPARepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u JOIN u.accounts a " +
            "WHERE u.userName = :userName AND a.active = SMMS.BankProject.entities.IsActive.YES")
    User findActiveUserByUserName(@Param("userName") String userName);

    Optional<User> findByUserName(String userName);

}