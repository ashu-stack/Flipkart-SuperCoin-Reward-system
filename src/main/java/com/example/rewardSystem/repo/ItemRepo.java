package com.example.rewardSystem.repo;

import com.example.rewardSystem.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepo extends JpaRepository<Item,Integer> {
}
