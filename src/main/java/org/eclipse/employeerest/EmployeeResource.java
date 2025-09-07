package org.eclipse.employeerest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.Arrays;
import java.util.List;

@Path("/employees")
public class EmployeeResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> getEmployees() {
        return Arrays.asList(
                new Employee(1, "Alice", "Developer", 60000),
                new Employee(2, "Bob", "Manager", 80000),
                new Employee(3, "Charlie", "Tester", 50000),
                new Employee(4, "Diana", "Developer", 65000),
                new Employee(5, "Ethan", "Designer", 55000)
        );
    }
}
