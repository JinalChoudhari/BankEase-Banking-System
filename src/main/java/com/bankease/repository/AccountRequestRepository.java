package com.bankease.repository;
import com.bankease.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface AccountRequestRepository extends JpaRepository<AccountRequest,Long>{
 List<AccountRequest> findByCustomerOrderByCreatedAtDesc(User customer);
 List<AccountRequest> findAllByOrderByCreatedAtDesc();
 long countByStatus(String status);
}
