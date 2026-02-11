package com.department.service.Impl;

import com.department.dao.repository.EmployeeRepository;
import com.department.dto.EmployeeCreateDto;
import com.department.dto.EmployeeResponseDto;
import com.department.mapper.EmployeeMapper;
import com.department.projection.EmployeeDepartmentProjection;
import com.department.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public void createEmployee(EmployeeCreateDto employeeCreateDto) {
        employeeRepository.save(employeeMapper.createDtoToEntity(employeeCreateDto));
    }

    @Override
    public void createEmployee(List<EmployeeCreateDto> employeeCreateDtoList) {
        employeeRepository.saveAll(employeeMapper.createDtoToEntity(employeeCreateDtoList));
    }

    @Override
    public EmployeeResponseDto getEmployeeInfo(Long id) {
        var projection = employeeRepository.findEmployeeInfoById(id);
        return employeeMapper.projectionToResponseDto(projection);
    }


    @Override
    public List<EmployeeResponseDto> getEmployeesInfo() {
        var projectionList = employeeRepository.getAllEmployeesInfo();

        Map<Long, List<EmployeeDepartmentProjection>> projectionMap = projectionList.stream()
                .collect(Collectors.groupingBy(EmployeeDepartmentProjection::getEmployeeId));

        List<EmployeeResponseDto> responseDtos = new ArrayList<>();

        for(var pList : projectionMap.entrySet()){
            responseDtos.add(employeeMapper.projectionToResponseDto(pList.getValue()));
        }
        return responseDtos;
    }
}
