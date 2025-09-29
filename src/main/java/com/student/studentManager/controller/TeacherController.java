package com.student.studentManager.controller;

import com.student.studentManager.entity.Teacher;
import com.student.studentManager.repo.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/teachers")
public class TeacherController {
    
    @Autowired
    private TeacherRepository teacherRepository;
    
    @GetMapping
    public String listTeachers(Model model) {
        try {
            model.addAttribute("teachers", teacherRepository.findAll());
            model.addAttribute("teacher", new Teacher()); // Add empty teacher for modal
            return "teachers/list";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading teachers: " + e.getMessage());
            return "error";
        }
    }
    
    // Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "teachers/add";
    }
    
    // Handle add form submission
    @PostMapping("/add")
    public String addTeacher(@ModelAttribute Teacher teacher) {
        try {
            teacherRepository.save(teacher);
            return "redirect:/teachers";
        } catch (Exception e) {
            return "redirect:/teachers?error=add";
        }
    }
    
    // Show edit form with teacher data
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid teacher ID"));
            model.addAttribute("teacher", teacher);
            return "teachers/edit"; // Return edit.html
        } catch (Exception e) {
            return "redirect:/teachers?error=notfound";
        }
    }
    
    // Handle edit form submission
    @PostMapping("/edit/{id}")
    public String updateTeacher(@PathVariable Long id, @ModelAttribute Teacher teacher) {
        try {
            teacher.setId(id);
            teacherRepository.save(teacher);
            return "redirect:/teachers";
        } catch (Exception e) {
            return "redirect:/teachers?error=update";
        }
    }
    
    // Handle delete
    @GetMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        try {
            teacherRepository.deleteById(id);
            return "redirect:/teachers";
        } catch (Exception e) {
            return "redirect:/teachers?error=delete";
        }
    }
    
    // AJAX endpoints (optional, keep if needed)
    @PostMapping("/api/add")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addTeacherAjax(@RequestBody Teacher teacher) {
        Map<String, Object> response = new HashMap<>();
        try {
            Teacher savedTeacher = teacherRepository.save(teacher);
            response.put("success", true);
            response.put("message", "Teacher added successfully");
            response.put("teacher", savedTeacher);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error adding teacher: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/api/edit/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateTeacherAjax(@PathVariable Long id, @RequestBody Teacher teacher) {
        Map<String, Object> response = new HashMap<>();
        try {
            teacher.setId(id);
            Teacher savedTeacher = teacherRepository.save(teacher);
            response.put("success", true);
            response.put("message", "Teacher updated successfully");
            response.put("teacher", savedTeacher);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error updating teacher: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/api/{id}")
    @ResponseBody
    public ResponseEntity<Teacher> getTeacherAjax(@PathVariable Long id) {
        try {
            Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid teacher ID"));
            return ResponseEntity.ok(teacher);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/api/delete/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteTeacherAjax(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            teacherRepository.deleteById(id);
            response.put("success", true);
            response.put("message", "Teacher deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error deleting teacher: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}