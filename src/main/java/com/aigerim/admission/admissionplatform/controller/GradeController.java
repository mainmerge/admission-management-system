package com.aigerim.admission.admissionplatform.controller;

import com.aigerim.admission.admissionplatform.entity.Grade;
import com.aigerim.admission.admissionplatform.repository.CourseRepository;
import com.aigerim.admission.admissionplatform.repository.GradeRepository;
import com.aigerim.admission.admissionplatform.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/grades")
public class GradeController {

    private final GradeRepository gradeRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public GradeController(
            GradeRepository gradeRepository,
            CourseRepository courseRepository,
            StudentRepository studentRepository
    ) {
        this.gradeRepository = gradeRepository;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    // 📌 Список оценок + поиск
    @GetMapping
    public String listGrades(
            @RequestParam(required = false) String keyword,
            Model model
    ) {
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("grades", gradeRepository.search(keyword));
        } else {
            model.addAttribute("grades", gradeRepository.findAll());
        }

        model.addAttribute("keyword", keyword);
        return "grades";
    }

    // ➕ Форма добавления оценки
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("grade", new Grade());
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("courses", courseRepository.findAll());
        return "grade-form";
    }

    // 💾 Сохранение оценки
    @PostMapping("/save")
    public String saveGrade(@ModelAttribute Grade grade) {
        gradeRepository.save(grade);
        return "redirect:/grades";
    }

    // 📊 Страница выбора курса для среднего балла
    @GetMapping("/average")
    public String averageForm(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "grade-average";
    }

    // 📊 Расчёт среднего балла по курсу
    @PostMapping("/average")
    public String calculateAverage(
            @RequestParam Long courseId,
            Model model
    ) {
        Double avg = gradeRepository.findAverageByCourse(courseId);

        model.addAttribute("average", avg);
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("selectedCourseId", courseId);

        return "grade-average";
    }
}
