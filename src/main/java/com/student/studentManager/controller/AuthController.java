package com.student.studentManager.controller;

import java.util.Optional;
import java.util.Set;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.student.studentManager.entity.Role;
import com.student.studentManager.entity.User;
import com.student.studentManager.repo.RoleRepository;
import com.student.studentManager.repo.UserRepository;

@Controller
public class AuthController {
    
	@Autowired
    private UserRepository userRepository;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }
       
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "auth/register";
    }
    public class PasswordTest {
        public static void main(String[] args) {
            System.out.println(new BCryptPasswordEncoder().encode("123456"));
        }
    }
       
    @PostMapping("/register")
    public String processRegistration(
        @RequestParam String username,
        @RequestParam String password,
        Model model) {
        
        try {
            System.out.println("[DEBUG] Starting registration for: " + username);
            
            // Kiểm tra username đã tồn tại chưa
            if (userRepository.findByUsername(username).isPresent()) {
                model.addAttribute("error", "Username đã tồn tại!");
                return "auth/register";
            }
            
            Role userRole = roleRepository.findByName("ROLE_USER");
            if (userRole == null) {
                System.out.println("[ERROR] ROLE_USER not found in database!");
                model.addAttribute("error", "Lỗi hệ thống: Role không tồn tại!");
                return "auth/register";
            }
            
            // Tạo user mới
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPassword(passwordEncoder.encode(password));
            newUser.setEnabled(true);
            newUser.setRoles(Set.of(userRole));
            
            // Lưu vào database
            User savedUser = userRepository.save(newUser);
            System.out.println("[DEBUG] User saved with ID: " + savedUser.getId());
            
            return "redirect:/login?registered=true";
            
        } catch (Exception e) {
            System.out.println("[ERROR] Registration failed: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Đăng ký thất bại: " + e.getMessage());
            return "auth/register";
        }
    }
}
