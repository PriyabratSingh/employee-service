package com.example.Employee.Service.controller;

import com.example.Employee.Service.dto.EmployeesDTO;
import com.example.Employee.Service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeServiceController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<Long> getEmployee(@PathVariable Long id) {
        Long emp = employeeService.getEmployeeById(id);
        if (emp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(emp); // 200 OK with employee JSON
    }


    @PostMapping()
    public ResponseEntity<Long> createEmployee(@RequestBody EmployeesDTO employees){
        EmployeesDTO employee =  employeeService.createEmployee(employees);
        return ResponseEntity.ok(employee.getId());
     }






}
