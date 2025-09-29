package com.student.studentManager.controller;

import com.student.studentManager.entity.Student;
import com.student.studentManager.entity.Major;
import com.student.studentManager.entity.ClassEntity;
import com.student.studentManager.service.StudentService;
import com.student.studentManager.repo.MajorRepository;
import com.student.studentManager.repo.ClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired private StudentService studentService;
    @Autowired private MajorRepository majorRepository;
    @Autowired private ClassRepository classRepository;

    @GetMapping
    public String listStudents(@RequestParam(value = "name", required = false) String name, Model model) {
        List<Student> students = studentService.searchStudents(name);
        model.addAttribute("students", students);
        model.addAttribute("majors", majorRepository.findAll());
        model.addAttribute("classes", classRepository.findAll());
        model.addAttribute("student", new Student());
        model.addAttribute("searchName", name);
        return "Student/students_list";
    }

    @PostMapping
    public String addStudent(@ModelAttribute Student student) {
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable Long id, @ModelAttribute Student student) {
        student.setId(id);
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    @ResponseBody
    public Student getStudentForEdit(@PathVariable Long id) {
        return studentService.getStudentById(id).orElse(null);
    }
}
