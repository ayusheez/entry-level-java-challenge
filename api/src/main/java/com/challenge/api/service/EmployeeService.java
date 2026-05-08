package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final List<Employee> employeeStore = new ArrayList<>();

    public EmployeeService() {
        Employee e1 = new EmployeeImpl();
        e1.setUuid(UUID.randomUUID());
        e1.setFirstName("Alice");
        e1.setLastName("Johnson");
        e1.setFullName("Alice Johnson");
        e1.setSalary(75000);
        e1.setAge(30);
        e1.setJobTitle("Software Engineer");
        e1.setEmail("alice.johnson@company.com");
        e1.setContractHireDate(Instant.parse("2021-06-01T00:00:00Z"));
        e1.setContractTerminationDate(null);

        Employee e2 = new EmployeeImpl();
        e2.setUuid(UUID.randomUUID());
        e2.setFirstName("Bob");
        e2.setLastName("Smith");
        e2.setFullName("Bob Smith");
        e2.setSalary(85000);
        e2.setAge(35);
        e2.setJobTitle("Senior Engineer");
        e2.setEmail("bob.smith@company.com");
        e2.setContractHireDate(Instant.parse("2019-03-15T00:00:00Z"));
        e2.setContractTerminationDate(null);

        employeeStore.add(e1);
        employeeStore.add(e2);
    }

    public List<Employee> getAllEmployees() {
        return employeeStore;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        return employeeStore.stream()
                .filter(e -> e.getUuid().equals(uuid))
                .findFirst()
                .orElse(null);
    }

    public Employee createEmployee(Employee employee) {
        employee.setUuid(UUID.randomUUID());
        employeeStore.add(employee);
        return employee;
    }
}
