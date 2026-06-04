package za.ac.cput.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.Entity.Employee;
import za.ac.cput.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private EmployeeService service;

    @Autowired
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Employee create(@RequestBody Employee employee) {
        return service.create(employee);
    }

    @GetMapping("/read/{employeeId}")
    public Employee read(@PathVariable("employeeId") String employeeId) {
        return service.read(employeeId);
    }

    @PutMapping("/update")
    public Employee update(@RequestBody Employee employee) {
        return service.update(employee);
    }

    @DeleteMapping("/delete/{employeeId}")
    public boolean delete(@PathVariable("employeeId") String employeeId) {
        return service.delete(employeeId);
    }

    @GetMapping("/getall")
    public List<Employee> getAll() {
        return service.getAll();
    }

}
