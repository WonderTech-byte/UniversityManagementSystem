package org.sammy.service;


import org.sammy.requestdto.StudentRequestDTO;
import org.sammy.responsedto.StudentResponseDTO;
import org.sammy.dtomapper.StudentDtoMapper;
import org.sammy.model.CourseModel;
import org.sammy.model.Department;
import org.sammy.model.Student;
import org.sammy.repository.CourseRepo;
import org.sammy.repository.DepartmentRepo;
import org.sammy.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.HashSet;
import java.util.List;
import java.util.Set;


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

    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO){
        Student student = studentDtoMapper.toEntity(studentRequestDTO,new HashSet<>(),null);

        studentRepo.save(student);
        return studentDtoMapper.toDTO(student);
    }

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
        if (student.getDepartment() != null){
            Set<CourseModel> courses = new HashSet<>(student.getCourses());
            courses.add(course);
            student.setCourses(courses);
            studentRepo.save(student);
        }
        return studentDtoMapper.toDTO(student);
    }

    public StudentResponseDTO removeCourse(Long studentId,String courseId) {
        Student student =  studentRepo.findById(studentId).get();
        CourseModel course = courseRepo.findById(courseId).get();

        Set<CourseModel> courses = new HashSet<>(student.getCourses());
        courses.remove(course);
        System.out.println(course.toString());
        student.setCourses(courses);
        studentRepo.save(student);
        return studentDtoMapper.toDTO(student);
    }

    public StudentResponseDTO removeStudentDepartment(Long studentId) {
        Student student =  studentRepo.findById(studentId).get();
        student.setDepartment(null);
        student.getCourses().clear();
        studentRepo.save(student);
        return studentDtoMapper.toDTO(student);
    }
}
