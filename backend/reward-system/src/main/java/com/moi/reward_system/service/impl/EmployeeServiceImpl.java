package com.moi.reward_system.service.impl;

import com.moi.reward_system.dto.EmployeeDTO;
import com.moi.reward_system.entity.Employee;
import com.moi.reward_system.repository.EmployeeRepository;
import com.moi.reward_system.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeDTO create(EmployeeDTO dto){
        log.info("Creating employee with email {}", dto.getEmail());
        Employee emp = Employee.builder()
                .name(dto.getName())
                .department(dto.getDepartment())
                .email(dto.getEmail())
                .build();

        return map(repo.save(emp));
    }

    public List<EmployeeDTO> getAll(){
        log.info("Fetching all employees");
        return repo.findAll().stream().map(this::map).toList();
    }

    public EmployeeDTO update(Long id, EmployeeDTO dto){
        log.info("Updating employee with id {}", id);
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));

        emp.setName(dto.getName());
        emp.setDepartment(dto.getDepartment());
        emp.setEmail(dto.getEmail());

        return map(repo.save(emp));
    }

    public void delete(Long id){
        log.info("Deleting employee with id {}", id);
        repo.deleteById(id);
    }

    private EmployeeDTO map(Employee e){
        EmployeeDTO dto = new EmployeeDTO();
        BeanUtils.copyProperties(e,dto);
        return dto;
    }
}