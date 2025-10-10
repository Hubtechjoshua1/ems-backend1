package net.hubtech.ems_backend.Service;

import net.hubtech.ems_backend.dto.EmployeeDto;
import net.hubtech.ems_backend.exception.ResourceNotFoundException;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId) throws ResourceNotFoundException;
    List<EmployeeDto>getAllEmployees();
    EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) throws ResourceNotFoundException;
    void deleteEmployee(Long employeeId) throws ResourceNotFoundException;
}
