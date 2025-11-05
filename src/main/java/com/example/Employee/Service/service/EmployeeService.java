package com.example.Employee.Service.service;

import com.example.Employee.Service.Repo.EmployeeRepo;
import com.example.Employee.Service.dto.EmployeesDTO;
import com.example.Employee.Service.model.Employees;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;


    public Long getEmployeeById(Long id) {

        Optional<Employees> emp =  employeeRepo.findById(id);

        return emp.isPresent()? emp.get().getId():0;
    }

    public EmployeesDTO createEmployee(EmployeesDTO employeeDTO) {
        Employees employee = new Employees();
        employee.setName(employeeDTO.getName());
        employee.setEmail(employeeDTO.getEmail());

        // Save to DB
        Employees savedEmployee = employeeRepo.save(employee);

        EmployeesDTO savedDTO = new EmployeesDTO();
        savedDTO.setId(savedEmployee.getId());
        savedDTO.setName(savedEmployee.getName());
        savedDTO.setEmail(savedEmployee.getEmail());

        return savedDTO;
    }
}
