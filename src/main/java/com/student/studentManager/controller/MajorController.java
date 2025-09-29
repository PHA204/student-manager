package com.student.studentManager.controller;

import com.student.studentManager.entity.Major;
import com.student.studentManager.service.MajorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/majors")
public class MajorController {

    @Autowired
    private MajorService majorService;

    @GetMapping
    public String listMajors(Model model) {
        model.addAttribute("majors", majorService.getAllMajors());
        model.addAttribute("major", new Major());
        return "majors/list";
    }

    @PostMapping
    public String addMajor(@ModelAttribute Major major) {
        majorService.saveMajor(major);
        return "redirect:/majors";
    }

    @PostMapping("/edit/{id}")
    public String updateMajor(@PathVariable Long id, @ModelAttribute Major major) {
        major.setId(id);
        majorService.saveMajor(major);
        return "redirect:/majors";
    }

    @GetMapping("/delete/{id}")
    public String deleteMajor(@PathVariable Long id) {
        majorService.deleteMajor(id);
        return "redirect:/majors";
    }
}