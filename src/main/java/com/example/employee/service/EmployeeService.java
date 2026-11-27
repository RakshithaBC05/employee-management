package com.example.employee.service;
import com.example.employee.entity.Employee;
import java.math.BigDecimal;
import java.util.List;
public interface EmployeeService {
    Employee add(Employee employee);
    List<Employee> getAll();
    Employee getById(Integer empno);
    Employee update(Integer empno, Employee employee);
    void delete(Integer empno);
    List<Employee> findByPrefix(String letter);
    List<Employee> findByExperience(int years);
    List<Employee> findBySalary(BigDecimal minSalary);
}
