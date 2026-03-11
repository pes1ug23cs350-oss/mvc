package com.studentmgmt.repository;

import com.studentmgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find a student by email
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find all students by course
     */
    List<Student> findByCourse(String course);

}
