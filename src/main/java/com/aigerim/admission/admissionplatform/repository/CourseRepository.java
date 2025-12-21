package com.aigerim.admission.admissionplatform.repository;

import com.aigerim.admission.admissionplatform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // 🔍 Поиск по названию курса (case-insensitive)
    List<Course> findByTitleContainingIgnoreCase(String keyword);
}
