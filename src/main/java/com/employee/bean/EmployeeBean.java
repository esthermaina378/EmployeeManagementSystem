
package com.employee.bean;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Named("employeeBean")
@ViewScoped
public class EmployeeBean implements Serializable {

    private EmployeeDAO employeeDAO;
    private Employee employee;
    private List<Employee> employees;

    @PostConstruct
    public void init() {
        employeeDAO = new EmployeeDAO();
        employee = new Employee();
        employees = new ArrayList<>();
        loadEmployees();
    }

    // Display all employees
    public void loadEmployees() {
        try {
            employees = employeeDAO.getAllEmployees();
        } catch (SQLException e) {
            showMessage("Error loading employees: " + e.getMessage(),
                    FacesMessage.SEVERITY_ERROR);
        }
    }

    // Add or update employee
    public void saveEmployee() {
        try {
            if (employee.getId() == 0) {
                employeeDAO.addEmployee(employee);
                showMessage("Employee added successfully!",
                        FacesMessage.SEVERITY_INFO);
            } else {
                employeeDAO.updateEmployee(employee);
                showMessage("Employee updated successfully!",
                        FacesMessage.SEVERITY_INFO);
            }

            employee = new Employee();
            loadEmployees();

        } catch (SQLException e) {
            showMessage("Error saving employee: " + e.getMessage(),
                    FacesMessage.SEVERITY_ERROR);
        }
    }

    // Select employee for editing
    public void editEmployee(Employee selectedEmployee) {
        employee = new Employee(
                selectedEmployee.getId(),
                selectedEmployee.getName(),
                selectedEmployee.getEmail(),
                selectedEmployee.getDepartment(),
                selectedEmployee.getPosition(),
                selectedEmployee.getSalary()
        );
    }

    // Delete employee
    public void deleteEmployee(int id) {
        try {
            employeeDAO.deleteEmployee(id);
            showMessage("Employee deleted successfully!",
                    FacesMessage.SEVERITY_INFO);
            loadEmployees();

            if (employee.getId() == id) {
                employee = new Employee();
            }

        } catch (SQLException e) {
            showMessage("Error deleting employee: " + e.getMessage(),
                    FacesMessage.SEVERITY_ERROR);
        }
    }

    // Clear form
    public void clearForm() {
        employee = new Employee();
    }

    // Display messages
    private void showMessage(String message, FacesMessage.Severity severity) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(severity, message, null));
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}
