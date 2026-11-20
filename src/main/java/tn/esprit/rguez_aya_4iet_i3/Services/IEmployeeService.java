package tn.esprit.rguez_aya_4iet_i3.Services;

import tn.esprit.rguez_aya_4iet_i3.Domain.Employee;

import java.util.List;

public interface IEmployeeService {
        Employee createEmployee(Employee employee);
        Employee getEmployeeById(Long id);
        Employee updateEmployee(Employee employee);
        void deleteEmployee(Long id);
        List<Employee> getAllEmployees();
}
