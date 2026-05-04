package com.example.rewardSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Integer order_id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @ManyToMany
    List<Item> list;
}
