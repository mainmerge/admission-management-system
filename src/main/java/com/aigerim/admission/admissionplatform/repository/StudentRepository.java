package com.aigerim.admission.admissionplatform.repository;

import com.aigerim.admission.admissionplatform.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Search students by full name (case-insensitive).
     * Used for search functionality on students page.
     */
    List<Student> findByFullNameContainingIgnoreCase(String keyword);

}
