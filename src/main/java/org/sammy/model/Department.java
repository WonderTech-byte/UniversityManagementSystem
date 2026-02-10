package org.sammy.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table (name = "department")
public class Department {

    @Id
    @Column(length=32, nullable=false)
    private String id;

    @Column(nullable=false)
    private String name;

    @OneToMany (mappedBy = "department",
        cascade = CascadeType.ALL
    )
    @JsonBackReference
    private Set<StudentModel> students = new HashSet<StudentModel>();

    @OneToMany(mappedBy = "department",
         cascade = CascadeType.ALL
    )
    @JsonBackReference
    private Set<CourseModel> courses = new HashSet<>();


}
