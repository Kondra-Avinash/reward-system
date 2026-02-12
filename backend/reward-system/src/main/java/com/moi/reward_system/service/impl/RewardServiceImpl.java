package com.moi.reward_system.service.impl;

import com.moi.reward_system.dto.RewardDTO;
import com.moi.reward_system.entity.Reward;
import com.moi.reward_system.entity.Employee;
import com.moi.reward_system.repository.RewardRepository;
import com.moi.reward_system.repository.EmployeeRepository;
import com.moi.reward_system.service.RewardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RewardServiceImpl implements RewardService {

    private final RewardRepository rewardRepo;
    private final EmployeeRepository employeeRepo;  // need this to fetch employee

    @Override
    public RewardDTO assignReward(RewardDTO dto) {

        // fetch the employee entity
        Employee emp = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + dto.getEmployeeId()));

        // create reward
        Reward reward = Reward.builder()
                .employee(emp)                 // set the employee object
                .rewardName(dto.getRewardName())
                .dateAwarded(dto.getDateAwarded())
                .build();

        Reward saved = rewardRepo.save(reward);

        // map back to DTO
        RewardDTO response = new RewardDTO();
        response.setId(saved.getId());
        response.setEmployeeId(saved.getEmployee().getId()); // store id in DTO
        response.setRewardName(saved.getRewardName());
        response.setDateAwarded(saved.getDateAwarded());

        return response;
    }

    @Override
    public List<RewardDTO> getAllRewards() {
        return rewardRepo.findAll().stream().map(r -> {
            RewardDTO dto = new RewardDTO();
            dto.setId(r.getId());
            dto.setEmployeeId(r.getEmployee() != null ? r.getEmployee().getId() : null);
            dto.setRewardName(r.getRewardName());
            dto.setDateAwarded(r.getDateAwarded());
            return dto;
        }).toList();
    }

    @Override
    public void deleteReward(Long id) {
        rewardRepo.deleteById(id);
    }
}