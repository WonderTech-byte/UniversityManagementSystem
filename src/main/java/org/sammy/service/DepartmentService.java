package org.sammy.service;

import org.sammy.dtomapper.DepartmentDTOMapper;
import org.sammy.model.CourseModel;
import org.sammy.model.Department;
import org.sammy.model.Student;
import org.sammy.repository.CourseRepo;
import org.sammy.repository.DepartmentRepo;
import org.sammy.repository.StudentRepo;
import org.sammy.requestdto.DepartmentRequestDTO;
import org.sammy.responsedto.DepartmentResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    DepartmentRepo departmentRepo;

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    DepartmentDTOMapper  departmentDTOMapper;

    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO departmentRequestDTO) {
        Department department = departmentDTOMapper.toEntity(departmentRequestDTO);
        departmentRepo.save(department);
        return departmentDTOMapper.toDTO(department);
    }

    public List<DepartmentResponseDTO> allDepartments() {

        return departmentRepo.findAll()
                .stream().map(department-> departmentDTOMapper.toDTO(department))
                .toList();
    }

    public void deleteDepartment(String id) {

        List <Student> students = studentRepo.findAllStudentByDepartment_Id(id);
        students.forEach(student -> student.setDepartment(null));
        departmentRepo.deleteById(id);
    }

    public DepartmentResponseDTO updateDepartment(String id,
                                                  DepartmentRequestDTO departmentRequestDTO) {
        Department department = departmentRepo.findById(id).orElse(null);
        if  (department != null
                && departmentRequestDTO.getName() != null
                && departmentRepo.findById(id).isPresent()) {
            departmentRepo.save(departmentDTOMapper.toEntity(departmentRequestDTO));
            List<Student> students = studentRepo.findAllStudentByDepartment_Id(id);
            students.forEach(student-> student.setDepartment(department));
        }
        return null;
    }



}
