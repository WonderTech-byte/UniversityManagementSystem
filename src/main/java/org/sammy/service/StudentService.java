package org.sammy.service;


import org.sammy.dto.StudentResponseDTO;
import org.sammy.dtomapper.StudentDtoMapper;
import org.sammy.model.CourseModel;
import org.sammy.model.Department;
import org.sammy.model.Student;
import org.sammy.repository.CourseRepo;
import org.sammy.repository.DepartmentRepo;
import org.sammy.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import java.util.List;


@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    StudentDtoMapper studentDtoMapper;
    @Autowired
    private DepartmentRepo departmentRepo;
    @Autowired
    private CourseRepo courseRepo;

    public List<StudentResponseDTO> findAll(){
        return  studentRepo.findAll().stream()
                .map(studentDtoMapper::toDTO).toList();
    }

    public StudentResponseDTO findById(Long id){
        return studentRepo.findById(id)
                .map(studentDtoMapper::toDTO).orElse(null);
    }

    public StudentResponseDTO addStudentDepartment(Long studentId,String departmentId){
        Department department =  departmentRepo.findById(departmentId).get();
        Student student =  studentRepo.findById(studentId).get();
        student.setDepartment(department);
        studentRepo.save(student);
        return studentDtoMapper.toDTO(student);
    }

    public StudentResponseDTO addCourse(Long studentId,String courseId){
        Student student =  studentRepo.findById(studentId).get();
        CourseModel course = courseRepo.findById(courseId).get();

        student.getCourses().size();

        student.getCourses().add(course);
        studentRepo.save(student);
        return studentDtoMapper.toDTO(student);
    }


}
