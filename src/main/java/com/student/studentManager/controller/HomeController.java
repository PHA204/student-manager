package com.student.studentManager.controller;

import com.student.studentManager.entity.Student;
import com.student.studentManager.repo.StudentRepository;
import com.student.studentManager.repo.ClassRepository;
import com.student.studentManager.repo.MajorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;

@Controller
@RequestMapping("/home")
public class HomeController {

    private final StudentRepository studentRepository;
    private final MajorRepository majorRepository;
    private final ClassRepository classRepository;

    public HomeController(StudentRepository studentRepository, MajorRepository majorRepository, ClassRepository classRepository) {
        this.studentRepository = studentRepository;
        this.majorRepository = majorRepository;
        this.classRepository = classRepository;
    }

    // Trang chủ với biểu đồ
    @GetMapping("")
    public String home(Model model) {
        List<Student> students = studentRepository.findAll();
        if (students == null || students.isEmpty()) {
            model.addAttribute("genderStats", new HashMap<>());
            model.addAttribute("majorStats", new HashMap<>());
            model.addAttribute("topMajorsStats", new HashMap<>());
            model.addAttribute("totalStudents", 0);
            return "home";
        }

        // Thống kê theo gender (lọc null để tránh NullPointerException)
        Map<String, Long> genderStats = students.stream()
                .filter(s -> s.getGender() != null) // Lọc bỏ gender null
                .collect(Collectors.groupingBy(Student::getGender, Collectors.counting()));

        // Thêm "Không xác định" nếu có gender null
        long nullGenderCount = students.stream()
                .filter(s -> s.getGender() == null)
                .count();
        if (nullGenderCount > 0) {
            genderStats.put("Không xác định", nullGenderCount);
        }
        
        Map<String, Long> majorStats = students.stream()
                .collect(Collectors.groupingBy(
                        s -> s.getMajor() != null && s.getMajor().getName() != null ? s.getMajor().getName() : "Không xác định",
                        Collectors.counting()
                ));
        
        Map<String, Long> topMajorsStats = majorStats.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        
        model.addAttribute("genderStats", genderStats);
        model.addAttribute("totalStudents", students.size());
        model.addAttribute("majorStats", majorStats);
        model.addAttribute("topMajorsStats", topMajorsStats); // Thêm dữ liệu top 5 majors
        return "home"; // Template home.html
    }
}
