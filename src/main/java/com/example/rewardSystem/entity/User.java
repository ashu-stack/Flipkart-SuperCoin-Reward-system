package com.example.rewardSystem.entity;

import com.example.rewardSystem.enums.Tier;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class User  {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID user_id;
    String name;
    String email;
    String pass;
    Tier tier;
    //one to one
    @OneToOne
    @JoinColumn(name = "wallet_id")
    Wallet wallet;

    @OneToMany(mappedBy = "user")
    List<Order> orderList;
}
