package za.ac.cput.Entity;
import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    private String employeeId;
    private String employeeName;
    private String employeeSurname;
    private double salary;
    private String email;

    protected Employee(){

    }

    private Employee(Builder builder){
        this.employeeId = builder.employeeId;
        this.employeeName = builder.employeeName;
        this.employeeSurname = builder.employeeSurname;
        this.salary = builder.salary;
        this.email = builder.email;

    }

    public String getEmployeeId(){ return this.employeeId; }

    public String getEmployeeName(){ return this.employeeName; }

    public String getEmployeeSurname(){ return this.employeeSurname; }

    public double getSalary(){ return this.salary; }

    public String getEmail(){ return this.email; }

    @Override
    public String toString(){
        return "Employee ID" + employeeId +
                "Employee Name" + employeeName +
                "Employee Surname" + employeeSurname +
                "Employee Salary" + salary +
                "Employee Email" + email;
    }

    public static class Builder {
        private String employeeId;
        private String employeeName;
        private String employeeSurname;
        private double salary;
        private String email;

        public Employee.Builder setEmployeeId(String employeeId){
            this.employeeId = employeeId;
            return this;
        }

        public Employee.Builder setEmployeeName(String employeeName){
            this.employeeName = employeeName;
            return this;
        }

        public Employee.Builder setEmployeeSurname(String employeeSurname){
            this.employeeSurname = employeeSurname;
            return this;

        }

        public Employee.Builder setSalary(double salary){
            this.salary = salary;
            return this;
        }

        public Employee.Builder setEmail(String email){
            this.email = email;
            return this;
        }

        public Builder copy(Employee employee){
            this.employeeId = employee.getEmployeeId();
            this.employeeName = employee.getEmployeeName();
            this.employeeSurname = employee.getEmployeeSurname();
            this.salary = employee.getSalary();
            this.email = employee.getEmail();
            return this;
        }

        public Employee build(){
            return new Employee(this);
        }
    }
}
