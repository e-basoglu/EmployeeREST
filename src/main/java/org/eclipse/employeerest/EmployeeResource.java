package org.eclipse.employeerest;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Path("/employees")
public class EmployeeResource {
    private static List<Employee> employeeList = new ArrayList<>(Arrays.asList(
            new Employee(1, "Alice", "Developer", 60000),
            new Employee(2, "Bob", "Manager", 80000),
            new Employee(3, "Charlie", "Tester", 50000),
            new Employee(4, "Diana", "Developer", 65000),
            new Employee(5, "Ethan", "Designer", 55000)
    ));


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> getEmployees() {
        return employeeList;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Employee addEmployee(Employee emp) {
        int newId = employeeList.size() + 1;
        emp.setId(newId);
        employeeList.add(emp);
        return emp;
    }
}
