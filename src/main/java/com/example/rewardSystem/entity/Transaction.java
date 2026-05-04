package com.example.rewardSystem.entity;

import com.example.rewardSystem.enums.State;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer transaction_id;

    @ManyToOne()
    User user;
    int order_id;

    State state;

}
