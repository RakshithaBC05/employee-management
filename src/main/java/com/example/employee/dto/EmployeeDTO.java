package com.example.employee.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeDTO {
    private Integer empno;
    @NotBlank @Size(max = 100)
    private String empName;
    @NotNull @PastOrPresent
    private LocalDate doj;
    @NotBlank @Size(max = 10)
    private String gender;
    @NotNull @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 8, fraction = 2)
    private BigDecimal bsalary;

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
