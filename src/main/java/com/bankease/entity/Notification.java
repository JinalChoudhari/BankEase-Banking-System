package com.bankease.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="notifications")
public class Notification {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User recipient;
 @Column(nullable=false,length=500) private String message;
 @Column(nullable=false) private String type="INFO";
 @Column(name="is_read",nullable=false) private boolean read=false;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Notification(){} public Notification(User u,String m,String t){recipient=u;message=m;type=t;}
 public Long getId(){return id;} public User getRecipient(){return recipient;} public String getMessage(){return message;}
 public String getType(){return type;} public boolean isRead(){return read;} public void setRead(boolean v){read=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
