package org.sammy.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
    private Set<Student> students = new HashSet<Student>();

    @OneToMany(mappedBy = "department",
         cascade = CascadeType.ALL
    )

    private Set<CourseModel> courses = new HashSet<>();


    @Override
    public int hashCode() {
        return courses.hashCode(); // courses is a Set<Course>
    }

    @Override
    public String toString() {
        return "Department{" + "courses=" + courses + "}";
    }

}
