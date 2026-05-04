package com.example.rewardSystem.repo;

import com.example.rewardSystem.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepo extends JpaRepository<Wallet, Integer> {

}
