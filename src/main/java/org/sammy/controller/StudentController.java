package org.sammy.controller;


import org.sammy.service.StudentService;
import org.sammy.dto.StudentResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService  studentService;

    @GetMapping("/all")
    public List<StudentResponseDTO> findAll(){
        return studentService.findAll();
    }

    @GetMapping("id/{id}")
    public StudentResponseDTO findById(@PathVariable Long id){
        return studentService.findById(id);
    }

    @PatchMapping("id/{id}/department/{departmentId}")
    public StudentResponseDTO updateDepartment(@PathVariable Long id,
                                               @PathVariable String departmentId){
        return studentService.addStudentDepartment(id,departmentId);
    }

    @PatchMapping("id/{id}/course/{courseId}")
    public StudentResponseDTO addCourse(@PathVariable Long id,
                                        @PathVariable String courseId){
        return studentService.addCourse(id,courseId);
    }
}
