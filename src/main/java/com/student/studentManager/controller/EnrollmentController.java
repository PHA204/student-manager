package com.student.studentManager.controller;

import com.student.studentManager.entity.Enrollment;
import com.student.studentManager.entity.Student;
import com.student.studentManager.entity.Course;
import com.student.studentManager.service.EnrollmentService;
import com.student.studentManager.repo.StudentRepository;
import com.student.studentManager.repo.CourseRepository;
import com.student.studentManager.repo.ClassRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {
    
    @Autowired
    private EnrollmentService enrollmentService;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private ClassRepository classRepository;
    
    @GetMapping
    public String listEnrollments(
        @RequestParam(value = "studentName", required = false) String studentName,
        @RequestParam(value = "courseName", required = false) String courseName,
        @RequestParam(value = "semester", required = false) String semester,
        Model model
    ) {
        List<Enrollment> enrollments;
        if (studentName != null || courseName != null || semester != null) {
            enrollments = enrollmentService.searchEnrollments(studentName, courseName, semester);
        } else {
            enrollments = enrollmentService.getAllEnrollments();
        }
        model.addAttribute("enrollments", enrollments);
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("classes", classRepository.findAll()); // Thêm danh sách classes
        model.addAttribute("enrollment", new Enrollment());
        return "enrollments/list";
    }
    
    @PostMapping
    public String addEnrollment(@ModelAttribute Enrollment enrollment) {
        enrollmentService.saveEnrollment(enrollment);
        return "redirect:/enrollments";
    }
    
    @PostMapping("/edit/{id}")
    public String updateEnrollment(@PathVariable Long id, @ModelAttribute Enrollment enrollment) {
        enrollment.setId(id);
        enrollmentService.saveEnrollment(enrollment);
        return "redirect:/enrollments";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return "redirect:/enrollments";
    }
}