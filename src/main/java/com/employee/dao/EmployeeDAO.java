
package com.employee.dao;
import com.employee.model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // Database connection details
    private final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private final String USER = "root";
    private final String PASSWORD = "";

    // Connect to MySQL
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 1. Add a new employee
    public void addEmployee(Employee employee) throws SQLException {

        String sql = "INSERT INTO employees "
                + "(name, email, department, position, salary) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getDepartment());
            ps.setString(4, employee.getPosition());
            ps.setDouble(5, employee.getSalary());

            ps.executeUpdate();
        }
    }

    // 2. View all employees
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee employee = new Employee();

                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setEmail(rs.getString("email"));
                employee.setDepartment(rs.getString("department"));
                employee.setPosition(rs.getString("position"));
                employee.setSalary(rs.getDouble("salary"));

                employees.add(employee);
            }
        }

        return employees;
    }

    // 3. Edit an existing employee
    public void updateEmployee(Employee employee) throws SQLException {

        String sql = "UPDATE employees SET name=?, email=?, "
                + "department=?, position=?, salary=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getDepartment());
            ps.setString(4, employee.getPosition());
            ps.setDouble(5, employee.getSalary());
            ps.setInt(6, employee.getId());

            ps.executeUpdate();
        }
    }

    // 4. Delete an employee
    public void deleteEmployee(int id) throws SQLException {

        String sql = "DELETE FROM employees WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}
