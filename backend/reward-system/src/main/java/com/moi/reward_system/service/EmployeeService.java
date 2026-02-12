package com.moi.reward_system.service;

import com.moi.reward_system.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeDTO create(EmployeeDTO dto);
    List<EmployeeDTO> getAll();
    EmployeeDTO update(Long id, EmployeeDTO dto);
    void delete(Long id);
}
