package com.campuslostfound.controller;

import com.campuslostfound.dto.ItemDTO;
import com.campuslostfound.dto.UserDTO;
import com.campuslostfound.entity.Item;
import com.campuslostfound.entity.User;
import com.campuslostfound.service.AuthService;
import com.campuslostfound.service.ItemService;
import com.campuslostfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private AuthService authService;
    
    @Autowired
    private ItemService itemService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/")
    public String home() {
        return "login";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            String firstName = user.getName().split(" ")[0];
            model.addAttribute("firstName", firstName);
        }
        
        List<Item> recentItems = itemService.getRecentItems(5);
        model.addAttribute("recentItems", recentItems);
        
        return "dashboard";
    }
    
    @GetMapping("/add-item")
    public String addItem() {
        return "add_item";
    }
    
    @GetMapping("/view-items")
    public String viewItems(Model model) {
        List<Item> items = itemService.getAllItems();
        model.addAttribute("items", items);
        return "view_items";
    }
    
    @GetMapping("/register")
    public String register() {
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(@RequestParam String firstName,
                              @RequestParam String lastName,
                              @RequestParam String email,
                              @RequestParam String password,
                              @RequestParam String studentId,
                              @RequestParam String mobileNumber,
                              RedirectAttributes redirectAttributes) {
        try {
            UserDTO userDTO = new UserDTO();
            userDTO.setName(firstName + " " + lastName);
            userDTO.setEmail(email);
            userDTO.setPassword(password);
            userDTO.setStudentId(studentId);
            userDTO.setMobileNumber("+91" + mobileNumber);
            
            authService.registerUser(userDTO);
            redirectAttributes.addFlashAttribute("success", "Account created successfully! Please login.");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Registration failed: " + e.getMessage());
            return "redirect:/register";
        }
    }
    
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                           @RequestParam String password,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        try {
            User user = authService.login(email, password);
            session.setAttribute("user", user);
            
            if (user.getRole() == User.UserRole.ADMIN) {
                return "redirect:/admin-dashboard";
            }
            
            return "redirect:/dashboard";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Invalid email or password");
            return "redirect:/";
        }
    }
    
    @PostMapping("/items")
    public String addItem(@RequestParam String title,
                         @RequestParam String description,
                         @RequestParam String location,
                         @RequestParam String status,
                         @RequestParam(required = false) Long categoryId,
                         HttpSession session,
                         RedirectAttributes redirectAttributes) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "redirect:/";
            }
            
            ItemDTO itemDTO = new ItemDTO();
            itemDTO.setTitle(title);
            itemDTO.setDescription(description);
            itemDTO.setLocation(location);
            itemDTO.setStatus(Item.ItemStatus.valueOf(status));
            itemDTO.setUserId(user.getId());
            if (categoryId != null) {
                itemDTO.setCategoryId(categoryId);
            }
            
            itemService.createItem(itemDTO);
            redirectAttributes.addFlashAttribute("success", "Item reported successfully!");
            return "redirect:/dashboard";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to report item: " + e.getMessage());
            return "redirect:/add-item";
        }
    }
    
    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }
        model.addAttribute("user", user);
        return "profile";
    }
    
    @PostMapping("/profile")
    public String updateProfile(@RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam String email,
                               @RequestParam String studentId,
                               @RequestParam(required = false) String nickname,
                               @RequestParam(required = false) String dateOfBirth,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "redirect:/";
            }
            
            user.setName(firstName + " " + lastName);
            user.setEmail(email);
            user.setStudentId(studentId);
            user.setNickname(nickname);
            user.setDateOfBirth(dateOfBirth);
            
            session.setAttribute("user", user);
            redirectAttributes.addFlashAttribute("success", "Profile updated successfully!");
            return "redirect:/profile";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update profile");
            return "redirect:/profile";
        }
    }
    
    @GetMapping("/feedback")
    public String feedback() {
        return "feedback";
    }
    
    @PostMapping("/feedback")
    public String submitFeedback(@RequestParam int rating,
                                @RequestParam String experience,
                                @RequestParam String suggestions,
                                RedirectAttributes redirectAttributes) {
        // Here you would save feedback to database
        redirectAttributes.addFlashAttribute("success", "Thank you for your feedback!");
        return "redirect:/dashboard";
    }
    
    @GetMapping("/my-activities")
    public String myActivities(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }
        
        List<Item> userItems = itemService.getAllItems().stream()
            .filter(item -> (item.getLostBy() != null && item.getLostBy().getId().equals(user.getId())) ||
                           (item.getFoundBy() != null && item.getFoundBy().getId().equals(user.getId())))
            .collect(java.util.stream.Collectors.toList());
        
        model.addAttribute("userItems", userItems);
        return "my_activities";
    }
    
    @PostMapping("/claim-item")
    public String claimItem(@RequestParam Long itemId,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "redirect:/";
            }
            
            itemService.claimItem(itemId, user.getId());
            redirectAttributes.addFlashAttribute("success", "Item claimed successfully! Email notification sent.");
            return "redirect:/view-items";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to claim item: " + e.getMessage());
            return "redirect:/view-items";
        }
    }
    

    
    @GetMapping("/admin-dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getRole() != User.UserRole.ADMIN) {
            return "redirect:/";
        }
        
        List<User> allUsers = userService.getAllUsers();
        List<Item> allItems = itemService.getAllItems();
        
        model.addAttribute("users", allUsers);
        model.addAttribute("items", allItems);
        model.addAttribute("totalUsers", allUsers.size());
        model.addAttribute("totalItems", allItems.size());
        
        return "admin_dashboard";
    }
}