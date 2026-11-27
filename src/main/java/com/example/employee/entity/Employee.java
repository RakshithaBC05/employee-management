package com.example.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name = "employee")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer empno;
    @NotBlank @Size(max = 100)
    @Column(name = "emp_name", nullable = false, length = 100)
    private String empName;
    @NotNull @PastOrPresent
    @Column(name = "doj", nullable = false)
    private LocalDate doj;
    @NotBlank @Size(max = 10)
    @Column(nullable = false, length = 10)
    private String gender;
    @NotNull @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 8, fraction = 2)
    @Column(name = "bsalary", nullable = false, precision = 10, scale = 2)
    private BigDecimal bsalary;
    public Employee() {}
    public Integer getEmpno() { return empno; }
    public void setEmpno(Integer empno) { this.empno = empno; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public LocalDate getDoj() { return doj; }
    public void setDoj(LocalDate doj) { this.doj = doj; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public BigDecimal getBsalary() { return bsalary; }
    public void setBsalary(BigDecimal bsalary) { this.bsalary = bsalary; }
}
