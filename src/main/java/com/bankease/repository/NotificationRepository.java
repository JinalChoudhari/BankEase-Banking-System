package com.bankease.repository;
import com.bankease.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,Long>{
 List<Notification> findTop50ByRecipientOrderByCreatedAtDesc(User recipient);
 long countByRecipientAndReadFalse(User recipient);
 Optional<Notification> findByIdAndRecipient(Long id,User recipient);
}
