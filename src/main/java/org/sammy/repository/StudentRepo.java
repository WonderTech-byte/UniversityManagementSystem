package org.sammy.repository;

import org.sammy.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<StudentModel,Long> {
    List<StudentModel> findByLastname(String name);
}
