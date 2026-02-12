package com.moi.reward_system.service;

import com.moi.reward_system.dto.RewardDTO;

import java.util.List;

public interface RewardService {

    RewardDTO assignReward(RewardDTO dto);      // <-- add this
    List<RewardDTO> getAllRewards();
    void deleteReward(Long id);
}