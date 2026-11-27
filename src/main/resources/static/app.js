
const API = "/api/v1/employees";

document.addEventListener("DOMContentLoaded", loadEmployees);

document.getElementById("employeeForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    const empNo = document.getElementById("empNo").value;

    const employee = {
        empName: document.getElementById("empName").value.trim(),
        doj: document.getElementById("doj").value,
        gender: document.getElementById("gender").value,
        bsalary: parseFloat(document.getElementById("bsalary").value)
    };

    if (!employee.empName || !employee.doj || !employee.gender ||
        !Number.isFinite(employee.bsalary) || employee.bsalary <= 0) {
        alert("Please enter valid employee details.");
        return;
    }

    if (employee.doj > new Date().toLocaleDateString("en-CA")) {
        alert("Date of joining cannot be in the future.");
        return;
    }

    try {
        const response = await fetch(empNo ? `${API}/${empNo}` : API, {
            method: empNo ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(employee)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert(empNo ? "Employee updated successfully!" : "Employee added successfully!");

        resetForm();
        loadEmployees();

    } catch (error) {
        alert("Error: " + error.message);
    }
});

async function loadEmployees() {
    try {
        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to load employees");
        }

        const employees = await response.json();
        displayEmployees(employees);

    } catch (error) {
        document.getElementById("employeeTable").innerHTML =
            `<tr><td colspan="6">${escapeHTML(error.message)}</td></tr>`;
    }
}

function displayEmployees(employees) {
    const table = document.getElementById("employeeTable");

    table.innerHTML = "";

    if (!employees || employees.length === 0) {
        table.innerHTML = '<tr><td colspan="6">No employee records found</td></tr>';
        return;
    }

    employees.forEach(emp => {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${escapeHTML(emp.empNo)}</td>
            <td>${escapeHTML(emp.empName)}</td>
            <td>${escapeHTML(emp.doj)}</td>
            <td>${escapeHTML(emp.gender)}</td>
            <td>${escapeHTML(emp.bsalary)}</td>
            <td>
                <button class="btn btn-warning btn-sm action-btn"
                    onclick="editEmployee(${Number(emp.empNo)})">Edit</button>

                <button class="btn btn-danger btn-sm action-btn"
                    onclick="deleteEmployee(${Number(emp.empNo)})">Delete</button>
            </td>
        `;

        table.appendChild(row);
    });
}

function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

async function editEmployee(id) {
    try {
        const response = await fetch(`${API}/${id}`);

        if (!response.ok) {
            throw new Error("Employee not found");
        }

        const emp = await response.json();

        document.getElementById("empNo").value = emp.empNo;
        document.getElementById("empName").value = emp.empName;
        document.getElementById("doj").value = emp.doj;
        document.getElementById("gender").value = emp.gender;
        document.getElementById("bsalary").value = emp.bsalary;

        document.getElementById("saveBtn").textContent = "Update Employee";

        window.scrollTo({ top: 0, behavior: "smooth" });

    } catch (error) {
        alert(error.message);
    }
}

async function deleteEmployee(id) {
    if (!confirm("Are you sure you want to delete this employee?")) {
        return;
    }

    try {
        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete employee");
        }

        alert("Employee deleted successfully!");
        loadEmployees();

    } catch (error) {
        alert(error.message);
    }
}

function resetForm() {
    document.getElementById("employeeForm").reset();
    document.getElementById("empNo").value = "";
    document.getElementById("saveBtn").textContent = "Add Employee";
}

async function searchPrefix() {
    const letter = document.getElementById("prefix").value.trim();

    if (!letter) {
        alert("Enter a name prefix");
        return;
    }

    searchReport(`/reports/prefix?${new URLSearchParams({letter})}`);
}

async function searchExperience() {
    const years = document.getElementById("years").value;

    if (years === "" || !Number.isInteger(Number(years)) || Number(years) < 0) {
        alert("Enter valid experience years");
        return;
    }

    searchReport(`/reports/experience?${new URLSearchParams({years})}`);
}

async function searchSalary() {
    const minSalary = document.getElementById("minSalary").value;

    if (minSalary === "" || !Number.isFinite(Number(minSalary)) || Number(minSalary) < 0) {
        alert("Enter a valid minimum salary");
        return;
    }

    searchReport(`/reports/salary?${new URLSearchParams({minSalary})}`);
}

async function searchReport(url) {
    try {
        const response = await fetch(API + url);

        if (!response.ok) {
            throw new Error("Report request failed");
        }

        const employees = await response.json();
        displayEmployees(employees);

    } catch (error) {
        alert(error.message);
    }
}
