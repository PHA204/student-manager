package com.student.studentManager.controller;

import com.student.studentManager.entity.ClassEntity;
import com.student.studentManager.entity.Student;
import com.student.studentManager.entity.Course;
import com.student.studentManager.entity.Teacher;
import com.student.studentManager.repo.ClassRepository;
import com.student.studentManager.repo.StudentRepository;
import com.student.studentManager.repo.CourseRepository;
import com.student.studentManager.repo.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/classes")
public class ClassController {
    
    @Autowired
    private ClassRepository classRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private TeacherRepository teacherRepository;
    
    @GetMapping
    public String listClasses(Model model) {
        model.addAttribute("classes", classRepository.findAll());
        return "classes/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("classEntity", new ClassEntity());        
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("teachers", teacherRepository.findAll());
        return "classes/add";
    }
    
    @PostMapping("/add")
    public String addClass(@ModelAttribute ClassEntity classEntity) {
        classRepository.save(classEntity);
        return "redirect:/classes";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        ClassEntity classEntity = classRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid class ID"));
        model.addAttribute("classEntity", classEntity);
      
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("teachers", teacherRepository.findAll());
        return "classes/edit";
    }
    
    @PostMapping("/edit/{id}")
    public String updateClass(@PathVariable Long id, @ModelAttribute ClassEntity classEntity) {
        classEntity.setId(id);
        classRepository.save(classEntity);
        return "redirect:/classes";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteClass(@PathVariable Long id) {
        classRepository.deleteById(id);
        return "redirect:/classes";
    }
}