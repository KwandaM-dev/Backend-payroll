package za.ac.cput.service;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.Entity.Employee;
import za.ac.cput.Factory.EmployeeFactory;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;
    private Employee employee = EmployeeFactory.createEmployeeFactory("1200", "Kwanda", "Mbayise", 30000.00f, "mbayisek@gmail.com");

    @Test
    void a_create() {
        Employee created= employeeService.create(employee);
        assertNotNull(created);
        System.out.println(created);
    }

    @Test
    void b_read() {
        Employee read = employeeService.read(employee.getEmployeeId());
        assertNotNull(read);
        System.out.println(read);
    }

    @Test
    void c_update() {
        Employee updated = new Employee.Builder().copy(employee).setSalary(450000.00f).build();
        Employee read = employeeService.update(updated);
        assertNotNull(read);
        System.out.println(read);
    }

   // @Test
    //void d_delete() {

    //}

    @Test
    void d_getAll() {
        System.out.println(employeeService.getAll());
    }
}