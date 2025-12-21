package com.aigerim.admission.admissionplatform.controller;

import com.aigerim.admission.admissionplatform.entity.Student;
import com.aigerim.admission.admissionplatform.repository.StudentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // 📌 список студентов + поиск
    @GetMapping
    public String listStudents(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute(
                    "students",
                    studentRepository.findByFullNameContainingIgnoreCase(keyword)
            );
        } else {
            model.addAttribute("students", studentRepository.findAll());
        }

        model.addAttribute("keyword", keyword);
        return "students";
    }

    // 📌 форма добавления
    @GetMapping("/new")
    public String newStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    // 📌 сохранить студента
    @PostMapping
    public String saveStudent(@ModelAttribute Student student) {
        studentRepository.save(student);
        return "redirect:/students";
    }

    // 📌 удалить студента (с защитой)
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, Model model) {
        try {
            studentRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute(
                    "error",
                    "Нельзя удалить студента, так как у него есть оценки"
            );
            model.addAttribute("students", studentRepository.findAll());
            return "students";
        }
        return "redirect:/students";
    }
}
