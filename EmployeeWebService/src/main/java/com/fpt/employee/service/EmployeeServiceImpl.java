package com.fpt.employee.service;

import com.fpt.employee.dao.EmployeeDAO;
import com.fpt.employee.model.Employee;
import java.util.List;
import javax.jws.WebService;

@WebService(endpointInterface = "service.EmployeeService")
public class EmployeeServiceImpl implements EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();

    @Override
    public List<Employee> getEmployees() {
        return dao.getAllEmployees();
    }

    @Override
    public void addEmployee(Employee e) {
        dao.addEmployee(e);
    }

    @Override
    public void updateEmployee(Employee e) {
        dao.updateEmployee(e);
    }
}
