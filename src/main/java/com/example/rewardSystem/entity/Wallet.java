package com.example.rewardSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.LinkedList;
import java.util.Queue;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer wallet_id;

    @OneToOne(mappedBy = "wallet")
    User user;

    @OneToMany
    Queue<Coins> coinsQueue = new LinkedList<>();
}
