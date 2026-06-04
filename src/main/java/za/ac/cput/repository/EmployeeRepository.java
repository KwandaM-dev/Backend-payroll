package za.ac.cput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.Entity.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
    Employee findByEmail(String email);
    List<Employee> findByEmployeeName(String EmployeeName);

}
