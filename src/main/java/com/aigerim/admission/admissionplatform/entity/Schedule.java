package com.aigerim.admission.admissionplatform.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "schedule")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "lesson_date", nullable = false)
    private LocalDate lessonDate;

    @Column(name = "lesson_time", nullable = false)
    private LocalTime lessonTime;

    public Schedule() {}

    public Schedule(Course course, LocalDate lessonDate, LocalTime lessonTime) {
        this.course = course;
        this.lessonDate = lessonDate;
        this.lessonTime = lessonTime;
    }

    public Long getId() {
        return id;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDate getLessonDate() {
        return lessonDate;
    }

    public LocalTime getLessonTime() {
        return lessonTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void setLessonDate(LocalDate lessonDate) {
        this.lessonDate = lessonDate;
    }

    public void setLessonTime(LocalTime lessonTime) {
        this.lessonTime = lessonTime;
    }
}
