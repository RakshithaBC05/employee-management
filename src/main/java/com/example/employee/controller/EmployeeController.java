package com.example.employee.controller;

import com.example.employee.dto.EmployeeDTO;
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }

    private Employee toEntity(EmployeeDTO dto) {
        Employee e = new Employee();
        e.setEmpno(dto.getEmpno());
        e.setEmpName(dto.getEmpName());
        e.setDoj(dto.getDoj());
        e.setGender(dto.getGender());
        e.setBsalary(dto.getBsalary());
        return e;
    }
    private EmployeeDTO toDTO(Employee e) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmpno(e.getEmpno());
        dto.setEmpName(e.getEmpName());
        dto.setDoj(e.getDoj());
        dto.setGender(e.getGender());
        dto.setBsalary(e.getBsalary());
        return dto;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> add(@Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(service.add(toEntity(dto))));
    }
    @GetMapping
    public List<EmployeeDTO> display() {
        return service.getAll().stream().map(this::toDTO).toList();
    }
    @GetMapping("/{empNo}")
    public EmployeeDTO getById(@PathVariable Integer empNo) {
        return toDTO(service.getById(empNo));
    }
    @PutMapping("/{empNo}")
    public EmployeeDTO update(@PathVariable Integer empNo, @Valid @RequestBody EmployeeDTO dto) {
        return toDTO(service.update(empNo, toEntity(dto)));
    }
    @DeleteMapping("/{empNo}")
    public ResponseEntity<Void> delete(@PathVariable Integer empNo) {
        service.delete(empNo);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/reports/prefix")
    public List<EmployeeDTO> byPrefix(@RequestParam String letter) {
        return service.findByPrefix(letter).stream().map(this::toDTO).toList();
    }
    @GetMapping("/reports/experience")
    public List<EmployeeDTO> byExperience(@RequestParam int years) {
        return service.findByExperience(years).stream().map(this::toDTO).toList();
    }
    @GetMapping("/reports/salary")
    public List<EmployeeDTO> bySalary(@RequestParam BigDecimal minSalary) {
        return service.findBySalary(minSalary).stream().map(this::toDTO).toList();
    }
}
