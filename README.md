# Employee Management System REST API

## Requirements
- JDK 17 or later
- Eclipse IDE with Spring Tools (or Maven support)
- MySQL Server

## Configure MySQL
Open `src/main/resources/application.properties` and replace `CHANGE_ME` with your MySQL password. The database `employee_db` is created automatically.

## Import into Eclipse
1. Extract the ZIP.
2. Open Eclipse and choose **File → Import → Maven → Existing Maven Projects**.
3. Browse to the `employee-management-api` folder and select `pom.xml`.
4. Finish, wait for Maven dependencies to download.
5. Run `EmployeeManagementApiApplication.java` as **Java Application** or **Spring Boot App**.

## API endpoints
Base URL: `http://localhost:8080/api/v1/employees`

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/v1/employees` | Add employee (201) |
| GET | `/api/v1/employees` | Display all employees (200) |
| GET | `/api/v1/employees/{empNo}` | Get one employee (200) |
| PUT | `/api/v1/employees/{empNo}` | Update employee (200) |
| DELETE | `/api/v1/employees/{empNo}` | Delete employee (204) |
| GET | `/api/v1/employees/reports/prefix?letter=A` | Name prefix report |
| GET | `/api/v1/employees/reports/experience?years=3` | Employees who joined before the cutoff date |
| GET | `/api/v1/employees/reports/salary?minSalary=30000` | Salary greater than or equal to amount |

## Sample POST JSON
```json
{
  "empName": "Ananya Rao",
  "doj": "2023-06-15",
  "gender": "Female",
  "bsalary": 45000.00
}
```
Dates use `yyyy-MM-dd`. Employee number is generated automatically.
