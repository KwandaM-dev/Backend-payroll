package za.ac.cput.service;

import za.ac.cput.Entity.Employee;

import java.util.List;

public interface IEmployeeService  extends IServices <Employee, String>{
    List<Employee> getAll();
}
