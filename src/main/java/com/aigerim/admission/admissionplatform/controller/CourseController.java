package com.aigerim.admission.admissionplatform.controller;

import com.aigerim.admission.admissionplatform.entity.Course;
import com.aigerim.admission.admissionplatform.repository.CourseRepository;
import com.aigerim.admission.admissionplatform.repository.TeacherRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public CourseController(CourseRepository courseRepository,
                            TeacherRepository teacherRepository) {
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

    @GetMapping
    public String listCourses(
            @RequestParam(required = false) String keyword,
            Model model
    ) {
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute(
                    "courses",
                    courseRepository.findByTitleContainingIgnoreCase(keyword)
            );
        } else {
            model.addAttribute("courses", courseRepository.findAll());
        }

        model.addAttribute("keyword", keyword);
        return "courses";
    }

    @GetMapping("/new")
    public String newCourse(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("teachers", teacherRepository.findAll());
        return "course-form";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute Course course) {
        courseRepository.save(course);
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String editCourse(@PathVariable Long id, Model model) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course id: " + id));

        model.addAttribute("course", course);
        model.addAttribute("teachers", teacherRepository.findAll());

        return "course-form";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id, Model model) {
        try {
            courseRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute(
                    "error",
                    "Нельзя удалить курс, так как он используется в расписании"
            );
            model.addAttribute("courses", courseRepository.findAll());
            return "courses";
        }
        return "redirect:/courses";
    }
}
