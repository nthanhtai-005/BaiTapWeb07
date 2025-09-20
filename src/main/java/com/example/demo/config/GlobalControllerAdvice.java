package com.example.demo.config;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {
    @ModelAttribute("studentName")
    public String studentName() {
        return "Nguyễn Thanh Tài"; 
    }

    @ModelAttribute("studentId")
    public String studentId() {
        return "23110308"; 
    }
}
