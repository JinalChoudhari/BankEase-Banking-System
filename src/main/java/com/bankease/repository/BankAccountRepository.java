package com.bankease.repository;
import com.bankease.entity.BankAccount; import com.bankease.entity.User; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.LockModeType; import java.util.*;
public interface BankAccountRepository extends JpaRepository<BankAccount,Long>{
 List<BankAccount> findByCustomer(User customer); Optional<BankAccount> findByAccountNumber(String accountNumber);
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select a from BankAccount a where a.accountNumber=:number") Optional<BankAccount> findByAccountNumberForUpdate(@Param("number") String number);
 long countByStatus(String status);
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select a from BankAccount a where a.id=:id") Optional<BankAccount> findByIdForUpdate(@Param("id") Long id);
}
