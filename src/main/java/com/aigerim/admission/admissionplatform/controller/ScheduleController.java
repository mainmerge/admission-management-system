package com.aigerim.admission.admissionplatform.controller;

import com.aigerim.admission.admissionplatform.entity.Schedule;
import com.aigerim.admission.admissionplatform.repository.CourseRepository;
import com.aigerim.admission.admissionplatform.repository.ScheduleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleRepository scheduleRepository;
    private final CourseRepository courseRepository;

    public ScheduleController(
            ScheduleRepository scheduleRepository,
            CourseRepository courseRepository
    ) {
        this.scheduleRepository = scheduleRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public String list(
            @RequestParam(required = false) String keyword,
            Model model
    ) {
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute(
                    "scheduleList",
                    scheduleRepository.findByCourse_TitleContainingIgnoreCase(keyword)
            );
        } else {
            model.addAttribute("scheduleList", scheduleRepository.findAll());
        }

        model.addAttribute("keyword", keyword);
        return "schedule";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("schedule", new Schedule());
        model.addAttribute("courses", courseRepository.findAll());
        return "schedule-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid schedule id: " + id));

        model.addAttribute("schedule", schedule);
        model.addAttribute("courses", courseRepository.findAll());
        return "schedule-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Schedule schedule) {
        scheduleRepository.save(schedule);
        return "redirect:/schedule";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        scheduleRepository.deleteById(id);
        return "redirect:/schedule";
    }
}
