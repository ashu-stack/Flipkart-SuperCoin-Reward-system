package com.example.rewardSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class Coins {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer coin_id;

    @ManyToOne
    @JoinColumn(name = "wallet_id")
    Wallet wallet;
    Integer currentDay;
    Integer expiryDate;
}
