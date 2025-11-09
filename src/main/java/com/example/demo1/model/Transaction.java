//package com.example.demo1.model;
//
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.math.BigDecimal;
//import java.time.OffsetDateTime;
//
//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Transaction {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//
//
//    @ManyToOne
//    @JoinColumn(name = "from_account_id")
//    private Account fromAccount;
//
//    // Many transactions can have the same "to account"
//    @ManyToOne
//    @JoinColumn(name = "to_account_id")
//    private Account toAccount;
//
//    private OffsetDateTime createdAt;
//
//    private String description;
//
//}
