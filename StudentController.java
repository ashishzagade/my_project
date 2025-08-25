package com.java.sms.controller;

import com.java.sms.entity.Student;
import com.java.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

   

    @GetMapping("/new")
    public String showNewForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }
    
    
        @GetMapping("/add")
        public String showAddForm(Model model) {
            model.addAttribute("student", new Student());
            return "add-student";
        
    }

}