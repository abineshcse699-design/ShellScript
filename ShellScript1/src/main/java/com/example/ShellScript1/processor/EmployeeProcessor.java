package com.example.ShellScript1.processor;
import com.example.ShellScript1.model.Employee;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@StepScope
public class EmployeeProcessor implements ItemProcessor<Employee, Employee> {

    @Value("#{jobParameters['processDate']}")
    private String processDate;

    @Override

    public Employee process(Employee employee) {

        System.out.println("Processing Date: " + processDate);

        employee.setProcessDate(processDate);

        return employee;
    }
}