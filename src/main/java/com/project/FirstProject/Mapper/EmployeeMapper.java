package com.project.FirstProject.Mapper;

import com.project.FirstProject.Dto.EmployeeDto;
import com.project.FirstProject.Entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToDto(Employee employee) {

        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee mapToEntity(EmployeeDto employeeDto) {

        Employee employee = new Employee();

        employee.setId(employeeDto.getId());
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());

        return employee;
    }
}