package za.ac.cput.Factory;

import za.ac.cput.util.Helper;
import za.ac.cput.Entity.Employee;

public class EmployeeFactory {

    public static Employee createEmployeeFactory(
            String employeeId,
            String employeeName,
            String employeeSurname,
            double salary,
            String email
    ){
        if (Helper.isNullOrEmpty(employeeId) ||  Helper.isNullOrEmpty(employeeName) ||
                Helper.isNullOrEmpty(employeeSurname) || Helper.isNullOrEmpty(email)) {
            return null;
        }

        if (salary <= 0) {
            return null;
        }

        if (!Helper.isValidEmail(email)) {
            return null;
        }

        return new za.ac.cput.Entity.Employee.Builder()
                .setEmployeeId(employeeId)
                .setEmployeeName(employeeName)
                .setEmployeeSurname(employeeSurname)
                .setSalary(salary)
                .setEmail(email)
                .build();


    }

}
