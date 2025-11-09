//package com.example.demo1.model;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.math.BigDecimal;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Account {
//
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//
//    private String accountNumber;
//
//    private String customerName;
//
//    private String password;
//
//    private BigDecimal balance;
//
//    @OneToOne
//    @JoinColumn(name = "profile_id")
//    private Profile profile;
//}
//
//
