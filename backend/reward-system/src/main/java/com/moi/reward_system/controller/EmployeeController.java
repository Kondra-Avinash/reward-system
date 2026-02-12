package com.moi.reward_system.controller;

import com.moi.reward_system.dto.EmployeeDTO;
import com.moi.reward_system.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(@RequestBody @Valid EmployeeDTO dto){
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public List<EmployeeDTO> all(){
        return service.getAll();
    }

    @PutMapping("/{id}")
    public EmployeeDTO update(@PathVariable Long id,@RequestBody EmployeeDTO dto){
        return service.update(id,dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}