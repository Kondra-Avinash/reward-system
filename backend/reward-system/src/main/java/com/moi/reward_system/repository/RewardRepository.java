package com.moi.reward_system.repository;

import com.moi.reward_system.entity.Reward;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RewardRepository extends JpaRepository<Reward, Long> {}
