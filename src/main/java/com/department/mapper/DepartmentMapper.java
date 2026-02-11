package com.department.mapper;

import com.department.dao.entity.DepartmentEntity;
import com.department.dto.DepartmentCreateDto;
import com.department.dto.DepartmentResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DepartmentMapper {
    public DepartmentEntity createDtoToEntity(DepartmentCreateDto departmentCreateDto){
        return new DepartmentEntity(
                departmentCreateDto.getName()
        );
    }

    public List<DepartmentEntity> createDtoToEntity(List<DepartmentCreateDto> departmentCreateDtoList){
        List<DepartmentEntity> entityList = new ArrayList<>();

        for(var d : departmentCreateDtoList){
            entityList.add(createDtoToEntity(d));
        }
        return entityList;
    }


    public DepartmentCreateDto entityToCreateDto(DepartmentEntity departmentEntity){
        return new DepartmentCreateDto(
                departmentEntity.getDepartmentName()
                );
    }

    public List<DepartmentCreateDto> entityToCreateDto(List<DepartmentEntity> departmentEntityList){
        List<DepartmentCreateDto> list = new ArrayList<>();

        for(var d : departmentEntityList){
            list.add(entityToCreateDto(d));
        }

        return list;
    }


}
