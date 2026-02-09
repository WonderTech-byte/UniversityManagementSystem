package org.sammy.service;

import org.sammy.model.StudentModel;
import org.sammy.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo  studentRepo;

    public List<StudentModel> findAll(){
        return studentRepo.findAll();
    }

    public void addStudent(StudentModel student){
        studentRepo.save(student);
    }

    public void  deleteStudentById(long id){
        studentRepo.deleteById(id);
    }

    public StudentModel findStudentById(long id){
       return studentRepo.findById(id)
                .orElse(new StudentModel());
    }

    public void updateStudentInfo(StudentModel student){
        studentRepo.save(student);
    }

    public List<String> getAllLastNames(){
        return studentRepo.findAll().stream()
                .map(StudentModel::getLastname)
                .toList();
    }

    public List<String> getAllFirstNames(){
        return studentRepo.findAll().stream()
                .map(StudentModel::getLastname)
                .toList();
    }




}
