package com.aigerim.admission.admissionplatform.repository;

import com.aigerim.admission.admissionplatform.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    // 🔍 Поиск по названию курса
    List<Schedule> findByCourse_TitleContainingIgnoreCase(String keyword);
}
