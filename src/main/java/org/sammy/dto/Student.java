package org.sammy.dto;

import jakarta.persistence.*;
import org.sammy.model.CourseModel;
import org.sammy.model.Department;
import org.sammy.model.StudentModel;

import java.util.Set;

public class Student {
    private long id;

    private String firstname;

    private String lastname;

    private String email;

    private Set<CourseModel> courses;

    private Department department;

    public Student(StudentModel student) {
        this.id = student.getId();
        this.firstname = student.getFirstname();
        this.lastname = student.getLastname();
        this.email = student.getEmail();
        this.courses = student.getCourses();
        this.department = student.getDepartment();
    }


}
