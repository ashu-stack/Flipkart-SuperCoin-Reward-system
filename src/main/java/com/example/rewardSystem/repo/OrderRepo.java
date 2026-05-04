package com.example.rewardSystem.repo;

import com.example.rewardSystem.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Integer > {

}
