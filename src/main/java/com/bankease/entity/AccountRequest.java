package com.bankease.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="account_requests")
public class AccountRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User customer;
 @Column(nullable=false) private String accountType;
 @Column(nullable=false) private String mobileNumber;
 private LocalDate dateOfBirth;
 @Column(length=500) private String address;
 private String nomineeName; private String nomineeRelationship;
 @Column(nullable=false,precision=15,scale=2) private BigDecimal initialDeposit;
 @Column(nullable=false) private String status="PENDING";
 private String adminNote;
 private LocalDateTime createdAt=LocalDateTime.now(); private LocalDateTime decidedAt;
 public Long getId(){return id;} public User getCustomer(){return customer;} public void setCustomer(User v){customer=v;}
 public String getAccountType(){return accountType;} public void setAccountType(String v){accountType=v;}
 public String getMobileNumber(){return mobileNumber;} public void setMobileNumber(String v){mobileNumber=v;}
 public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;}
 public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public String getNomineeName(){return nomineeName;} public void setNomineeName(String v){nomineeName=v;}
 public String getNomineeRelationship(){return nomineeRelationship;} public void setNomineeRelationship(String v){nomineeRelationship=v;}
 public BigDecimal getInitialDeposit(){return initialDeposit;} public void setInitialDeposit(BigDecimal v){initialDeposit=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getAdminNote(){return adminNote;} public void setAdminNote(String v){adminNote=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getDecidedAt(){return decidedAt;} public void setDecidedAt(LocalDateTime v){decidedAt=v;}
}
