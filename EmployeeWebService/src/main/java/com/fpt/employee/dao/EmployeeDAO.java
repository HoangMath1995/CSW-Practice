package com.fpt.employee.dao;

import com.fpt.employee.model.Employee;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM employee")) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public void addEmployee(Employee e) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO employee(name, salary) VALUES (?, ?)")) {
            ps.setString(1, e.getName());
            ps.setDouble(2, e.getSalary());
            ps.executeUpdate();
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    public void updateEmployee(Employee e) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE employee SET name=?, salary=? WHERE id=?")) {
            ps.setString(1, e.getName());
            ps.setDouble(2, e.getSalary());
            ps.setInt(3, e.getId());
            ps.executeUpdate();
        } catch (Exception ex) { ex.printStackTrace(); }
    }
}

