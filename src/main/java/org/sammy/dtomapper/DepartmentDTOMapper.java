package org.sammy.dtomapper;

import org.sammy.model.Department;
import org.sammy.requestdto.DepartmentRequestDTO;
import org.sammy.responsedto.DepartmentResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class DepartmentDTOMapper {

    public DepartmentResponseDTO toDTO(Department department){
        DepartmentResponseDTO newDepartment = new DepartmentResponseDTO();
        newDepartment.setId(department.getId());
        newDepartment.setName(department.getName());
        return newDepartment;
    }

    public Department toEntity(DepartmentRequestDTO department){
        Department newDepartment = new Department();
        newDepartment.setId(department.getId());
        newDepartment.setName(department.getName());
        return newDepartment;
    }
}
