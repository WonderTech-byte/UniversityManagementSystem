package org.sammy.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
@Data
public class CourseModel {

    @Id
    @Column(nullable = false)
    private String courseId;

    @Column(nullable = false)
    private String courseTitle;

    @Column(nullable = false)
    private String courseCode;

    @ManyToMany(mappedBy = "courses")
    private Set<StudentModel> students = new HashSet<>();

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "department_id")
    private Department department;

}
