package com.aigerim.admission.admissionplatform.repository;

import com.aigerim.admission.admissionplatform.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {

    // 🔍 Поиск по имени студента ИЛИ названию курса
    @Query("""
        SELECT g
        FROM Grade g
        WHERE LOWER(g.student.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(g.course.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    List<Grade> search(@Param("keyword") String keyword);

    // 📊 Средний балл по курсу
    @Query("""
        SELECT AVG(g.grade)
        FROM Grade g
        WHERE g.course.id = :courseId
    """)
    Double findAverageByCourse(@Param("courseId") Long courseId);
}
