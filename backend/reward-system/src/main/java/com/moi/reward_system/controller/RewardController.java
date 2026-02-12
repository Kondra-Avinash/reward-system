package com.moi.reward_system.controller;

import com.moi.reward_system.dto.RewardDTO;
import com.moi.reward_system.service.RewardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@RequiredArgsConstructor
public class RewardController {

    private final RewardService service;

    @PostMapping
    public RewardDTO assign(@RequestBody RewardDTO dto) {
        return service.assignReward(dto);
    }

    @GetMapping
    public java.util.List<RewardDTO> all() {
        return service.getAllRewards();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteReward(id);
    }
}