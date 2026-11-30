package com.bankease.service;
import com.bankease.entity.*; import com.bankease.repository.NotificationRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service public class NotificationService{
 private final NotificationRepository repo; public NotificationService(NotificationRepository r){repo=r;}
 public void send(User u,String message,String type){repo.save(new Notification(u,message,type));}
 public List<Notification> latest(User u){return repo.findTop50ByRecipientOrderByCreatedAtDesc(u);}
 public long unread(User u){return repo.countByRecipientAndReadFalse(u);}
 @Transactional public void markRead(User u,Long id){repo.findByIdAndRecipient(id,u).ifPresent(n->n.setRead(true));}
 @Transactional public void markAllRead(User u){repo.findTop50ByRecipientOrderByCreatedAtDesc(u).forEach(n->n.setRead(true));}
}
