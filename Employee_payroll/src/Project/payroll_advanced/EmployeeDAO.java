package Project.payroll_advanced;
import java.util.*;
public interface EmployeeDAO {
    void addEmployee(Employee e);
    java.util.List<Employee> getAllEmployees();
}