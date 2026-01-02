package com.startup.startupignite.MyController;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.startup.startupignite.StartUPEntity.User;
import com.startup.startupignite.service.implementation.AdminService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // Admin Home
    @GetMapping("/home")
    public String loadHome(Model model) {
        model.addAttribute("totalStartups", adminService.countStartups());
        model.addAttribute("totalInvestors", adminService.countInvestors());
        model.addAttribute("pendingApprovals", adminService.countPendingApprovals());
        return "admin-home";
    }

    // Manage Startups
    @GetMapping("/startups")
    public String manageStartups(Model model) {
        model.addAttribute("startups", adminService.getAllStartups());
        return "admin-manage-startups";
    }

    // Manage Investors
    @GetMapping("/investors")
    public String manageInvestors(Model model) {
        model.addAttribute("investors", adminService.getAllInvestors());
        return "admin-manage-investors";
    }

    // Add/Edit Startup
    @GetMapping("/startup/edit/{id}")
    public String editStartup(@PathVariable Long id, Model model) {
        User startup = adminService.getUserById(id);
        model.addAttribute("startup", startup);
        return "admin-edit-startup";
    }

    @PostMapping("/startup/save")
    public String saveStartup(@ModelAttribute User startup,
                              @RequestParam("logo") MultipartFile logoFile) {
        adminService.saveUser(startup, logoFile);
        return "redirect:/admin/startups";
    }

    // Delete Startup
    @GetMapping("/startup/delete/{id}")
    public String deleteStartup(@PathVariable Long id) {
        adminService.deleteUser(id);
        return "redirect:/admin/startups";
    }

    // Similar endpoints can be created for investors
}



// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestMapping;

// @Controller
// @RequestMapping("/admin")
// public class AdminController {

//     @GetMapping("/home")
//     public String loadhome() {
//         return "admin-home.html";     
//     }
// }
