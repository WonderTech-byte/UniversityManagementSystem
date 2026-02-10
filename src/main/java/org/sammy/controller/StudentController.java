package org.sammy.controller;

import org.sammy.model.Department;
import org.sammy.model.StudentModel;
import org.sammy.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/all")
    public List<StudentModel> allStudents(){
        return studentService.findAll();
    }

    @GetMapping("/firstnames")
    public List<String> allStudentFirstsName(){
        System.out.println(studentService.findAll());
        return studentService.getAllFirstNames();
    }

    @GetMapping("/lastnames")
    public List<String> allStudentLastsName(){
        System.out.println(studentService.findAll());
        return studentService.getAllLastNames();
    }

    @PostMapping("/add")
    public void addStudent(@RequestBody StudentModel student){
        studentService.addStudent(student);
    }

    @PutMapping("/update")
    public void updateStudent(@RequestParam StudentModel student){
        studentService.updateStudentInfo(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable long id){
        studentService.deleteStudentById(id);
    }

    @GetMapping("/id/{id}")
    public StudentModel getStudentById(@PathVariable long id){
        return studentService.findStudentById(id);
    }

    @PatchMapping("/{id}/department/{departmentId}")
    public void addStudentDepartment (@PathVariable long id,
                                      @PathVariable String departmentId){
        studentService.addStudentDepartment(id, departmentId);
    }
}
