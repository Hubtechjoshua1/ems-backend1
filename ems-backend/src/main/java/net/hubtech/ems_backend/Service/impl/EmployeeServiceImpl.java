package net.hubtech.ems_backend.Service.impl;

import lombok.AllArgsConstructor;
import net.hubtech.ems_backend.Repository.EmployeeRepository;
import net.hubtech.ems_backend.Service.EmployeeService;
import net.hubtech.ems_backend.dto.EmployeeDto;
import net.hubtech.ems_backend.entity.Employee;
import net.hubtech.ems_backend.exception.ResourceNotFoundException;
import net.hubtech.ems_backend.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) throws ResourceNotFoundException {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Employee with id :"+employeeId+" doesn't exists"));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }
}
