package net.hubtech.ems_backend.Service;

import net.hubtech.ems_backend.dto.EmployeeDto;
import net.hubtech.ems_backend.exception.ResourceNotFoundException;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId) throws ResourceNotFoundException;
}
