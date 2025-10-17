package com.campuslostfound.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.campuslostfound.entity.User;

@Controller
public class ErrorController implements org.springframework.boot.web.servlet.error.ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        
        // If user is logged in, redirect to dashboard instead of login
        if (user != null) {
            return "redirect:/dashboard";
        }
        
        // If not logged in, redirect to login page
        return "redirect:/";
    }
}