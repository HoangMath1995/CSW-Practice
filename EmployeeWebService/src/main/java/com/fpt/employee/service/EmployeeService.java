package com.fpt.employee.service;

import com.fpt.employee.model.Employee;
import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public interface EmployeeService {
    @WebMethod List<Employee> getEmployees();
    @WebMethod void addEmployee(Employee e);
    @WebMethod void updateEmployee(Employee e);
}

