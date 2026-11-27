package com.example.employee.service;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repository;
    public EmployeeServiceImpl(EmployeeRepository repository) { this.repository = repository; }
    public Employee add(Employee employee) {
        validate(employee);
        employee.setEmpno(null);
        return repository.save(employee);
    }
    @Transactional(readOnly = true)
    public List<Employee> getAll() { return repository.findAll(); }
    @Transactional(readOnly = true)
    public Employee getById(Integer empno) {
        return repository.findById(empno).orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + empno));
    }
    public Employee update(Integer empno, Employee employee) {
        Employee old = getById(empno);
        validate(employee);
        old.setEmpName(employee.getEmpName());
        old.setDoj(employee.getDoj());
        old.setGender(employee.getGender());
        old.setBsalary(employee.getBsalary());
        return repository.save(old);
    }
    public void delete(Integer empno) {
        Employee employee = getById(empno);
        repository.delete(employee);
    }
    @Transactional(readOnly = true)
    public List<Employee> findByPrefix(String letter) {
        if (letter == null || letter.isBlank()) throw new IllegalArgumentException("letter must not be blank");
        return repository.findByEmpNameStartingWithIgnoreCase(letter.trim());
    }
    @Transactional(readOnly = true)
    public List<Employee> findByExperience(int years) {
        if (years < 0) throw new IllegalArgumentException("years must be zero or positive");
        LocalDate cutoffDate = LocalDate.now().minusYears(years);
        return repository.findByDojBefore(cutoffDate);
    }
    @Transactional(readOnly = true)
    public List<Employee> findBySalary(BigDecimal minSalary) {
        if (minSalary == null || minSalary.signum() <= 0) throw new IllegalArgumentException("minSalary must be greater than zero");
        return repository.findByBsalaryGreaterThanEqual(minSalary);
    }
    private void validate(Employee e) {
        if (e.getEmpName() == null || e.getEmpName().isBlank()) throw new IllegalArgumentException("Employee name is required");
        if (e.getDoj() == null || e.getDoj().isAfter(LocalDate.now())) throw new IllegalArgumentException("Joining date cannot be in the future");
        if (e.getBsalary() == null || e.getBsalary().signum() <= 0) throw new IllegalArgumentException("Salary must be greater than zero");
    }
}
