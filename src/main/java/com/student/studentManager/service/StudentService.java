package com.student.studentManager.service;

import com.student.studentManager.entity.Student;
import com.student.studentManager.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Lấy tất cả sinh viên
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Lấy sinh viên theo ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Lưu hoặc cập nhật sinh viên
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Xóa sinh viên theo ID
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Tìm kiếm sinh viên theo tên
    public List<Student> searchStudents(String name) {
        if (name == null || name.trim().isEmpty()) {
            return getAllStudents();
        }
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
}