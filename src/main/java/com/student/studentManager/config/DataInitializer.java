package com.student.studentManager.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import com.student.studentManager.entity.Role;
import com.student.studentManager.entity.User;
import com.student.studentManager.repo.RoleRepository;
import com.student.studentManager.repo.UserRepository;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Tạo roles nếu chưa có
        if (roleRepository.findByName("ROLE_USER") == null) {
            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepository.save(userRole);
        }
        
        if (roleRepository.findByName("ROLE_ADMIN") == null) {
            Role adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            roleRepository.save(adminRole);
        }
        
        // Tạo user admin nếu chưa có
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); // Mật khẩu mặc định
            admin.setEnabled(true);
            admin.setRoles(Set.of(roleRepository.findByName("ROLE_ADMIN")));
            userRepository.save(admin);
            System.out.println("[DEBUG] Admin user created with password: admin123");
        }
        
        System.out.println("Roles and admin user initialized successfully!");
    }
}