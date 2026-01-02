package com.startup.startupignite.MyController;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.startup.startupignite.StartUPEntity.Investor;
import com.startup.startupignite.StartUPEntity.Pitch;
import com.startup.startupignite.StartUPEntity.User;
import com.startup.startupignite.service.InvestorService;
import com.startup.startupignite.service.implementation.StartupImplement;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/startup")
public class StartUpController {

    @Autowired
    private StartupImplement startupService;

    @Autowired
    private InvestorService investorService;

    // 🔹 Home/Dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "startup-home"; // ✅ match your file
    }

    @GetMapping("/home")
    public String home() {
        return "redirect:/startup/startup-home"; // ✅ redirect to same
    }

    // 🔹 Profile
       @GetMapping("/profile")
public String profile(Model model, HttpSession session) {
    User startup = startupService.getCurrentStartup(session);
    if (startup == null) {
        return "redirect:/startup/dashboard"; // redirect to login or home if no startup in session
    }
    model.addAttribute("startup", startup);
    return "startup-profile";
}

@GetMapping("/profile/edit")
public String editProfile(Model model, HttpSession session) {
    User startup = startupService.getCurrentStartup(session);
    if (startup == null) {
        return "redirect:/"; // redirect if no startup
    }
    model.addAttribute("startup", startup);
    return "edit-startup-profile";
}

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User startup, HttpSession session) {
        startupService.updateProfile(startup, session);
        session.setAttribute("loggedInUser", startup);
        return "redirect:/startup/profile";
    }


    // 🔹 Pitch Deck
    @GetMapping("/pitch")
    public String pitchPage() {
        return "startup-pitch"; // ✅ match your file
    }

    @PostMapping("/pitch")
    public String submitPitch(@ModelAttribute Pitch entity, HttpSession session) {
        startupService.submitPitch(entity, session);
        return "redirect:/startup/dashboard";
    }

    // 🔹 Investors
    @GetMapping("/investors")
    public String investors(Model model) {
        List<Investor> investors = investorService.getAllInvestors();
        model.addAttribute("investors", investors);
        return "startup-investors"; // ✅ match your file
    }

    // 🔹 Idea
    @GetMapping("/idea")
    public String ideaPage() {
        return "startup-idea"; // ✅ match your file
    }

    @PostMapping("/idea/submit")
    public String submitIdea(@ModelAttribute Pitch idea, HttpSession session) {
        startupService.submitPitch(idea, session);
        return "redirect:/startup/dashboard";
    }

    // 🔹 Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }


    // 🔹 Save Idea Page (GET)
@GetMapping("/saveidea")
public String showSaveIdeaPage() {
    return "startup-saveidea"; // this loads templates/startup-saveidea.html
}




// 🔹 Handle Idea Submission (POST)
@PostMapping("/saveidea")
public String saveIdea(@RequestParam("ideaTitle") String ideaTitle,
                       @RequestParam("ideaDescription") String ideaDescription,
                       Model model,
                       HttpSession session) {
    // You can connect this to DB later
    System.out.println("Idea saved: " + ideaTitle + " | " + ideaDescription);

    model.addAttribute("message", "Your idea has been saved successfully!");
    return "startup-success"; // loads templates/startup-success.html
}


    
}


























// package com.startup.startupignite.MyController;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;

// import com.startup.startupignite.StartUPEntity.Investor;
// import com.startup.startupignite.StartUPEntity.Pitch;
// import com.startup.startupignite.StartUPEntity.User;
// import com.startup.startupignite.service.InvestorService;
// import com.startup.startupignite.service.implementation.StartupImplement;

// import jakarta.servlet.http.HttpSession;

// @Controller
// @RequestMapping("/startup")
// public class StartUpController {

//     @Autowired
//     private StartupImplement startupService;

//     @Autowired
//     private InvestorService investorService;

//     // ---------------- Dashboard ----------------
//     @GetMapping("/dashboard")
//     public String dashboard() {
//         return "startup-dashboard";
//     }

//     @GetMapping("/home")
//     public String home() {
//         return "redirect:/startup/dashboard";
//     }

//     // ---------------- Profile ----------------
//  @GetMapping("/profile")
// public String profile(Model model, HttpSession session) {
//     User startup = startupService.getCurrentStartup(session); // now returns User
//     model.addAttribute("startup", startup);
//     return "startup-profile";
// }

// @GetMapping("/profile/edit")
// public String editProfile(Model model, HttpSession session) {
//     User user = (User) session.getAttribute("loggedInUser");
//     model.addAttribute("user", user);
//     return "startup-editprofile";
// }


// @PostMapping("/updateProfile")
// public String updateProfile(@ModelAttribute User startup, HttpSession session) {
//     startupService.updateProfile(startup, session); // service updates DB
//     session.setAttribute("startup", startup); // refresh session
//     return "redirect:/startup/profile";
// }


//     // ---------------- Pitch Deck ----------------
//     @GetMapping("/pitch")
//     public String pitchPage() {
//         return "startup-pitch";
//     }

//     @PostMapping("/pitch")
//     public String submitPitch(@ModelAttribute Pitch entity, HttpSession session) {
//         startupService.submitPitch(entity, session);
//         return "redirect:/startup/dashboard";
//     }

//     // ---------------- Investors ----------------
//     @GetMapping("/investors")
//     public String investors(Model model) {
//         List<Investor> investors = investorService.getAllInvestors();
//         model.addAttribute("investors", investors);
//         return "startup-investors";
//     }

//     // ---------------- Idea ----------------
//     @GetMapping("/idea")
//     public String ideaPage() {
//         return "startup-idea";
//     }

//     @PostMapping("/idea/submit")
//     public String submitIdea(@ModelAttribute Pitch idea, HttpSession session) {
//         startupService.submitPitch(idea, session);
//         return "redirect:/startup/dashboard";
//     }

//     // ---------------- Logout ----------------
//     @GetMapping("/logout")
//     public String logout(HttpSession session) {
//         session.invalidate();
//         return "redirect:/"; // send back to home/login page
//     }
// }
















// package com.startup.startupignite.MyController;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;


// import com.startup.startupignite.StartUPEntity.Investor;
// import com.startup.startupignite.StartUPEntity.Pitch;
// import com.startup.startupignite.service.InvestorService;
// import com.startup.startupignite.service.implementation.StartupImplement;

// import jakarta.servlet.http.HttpSession;


// @Controller
// @RequestMapping("/startup")
// public class StartUpController {

//     @Autowired
//     private StartupImplement startupService;

//     @Autowired
//     private InvestorService investorService;

//     // Dashboard
//     @GetMapping("/dashboard")
//     public String dashboard() {
//         return "startup-dashboard";
//     }

//     // Home → redirect to dashboard
//     @GetMapping("/home")
//     public String home() {
//         return "redirect:/startup/dashboard";
//     }

//     // Profile
//     @GetMapping("/profile")
//     public String profile() {
//         return "startup-profile";
//     }

//     // Edit Profile
//     @GetMapping("/profile/edit")
//     public String editProfile() {
//         return "startup-editprofile";
//     }

//     // Pitch Deck
//     @GetMapping("/pitch")
//     public String pitchPage() {
//         return "startup-pitch";
//     }

//     @PostMapping("/pitch")
//     public String submitPitch(@ModelAttribute Pitch entity, HttpSession session) {
//         startupService.submitPitch(entity, session);
//         return "redirect:/startup/dashboard";
//     }

//     // Investors
//     @GetMapping("/investors")
//     public String investors(Model model) {
//         List<Investor> investors = investorService.getAllInvestors();
//         model.addAttribute("investors", investors);
//         return "startup-investors";
//     }

//     // Idea
//     @GetMapping("/idea")
//     public String ideaPage() {
//         return "startup-idea";
//     }

//     @PostMapping("/idea/submit")
//     public String submitIdea(@ModelAttribute Pitch idea, HttpSession session) {
//         // reuse Pitch or create Idea entity
//         startupService.submitPitch(idea, session);
//         return "redirect:/startup/dashboard";
//     }

    
// }




















// @Controller
// @RequestMapping("/startup")
// public class StartUpController {

//     @Autowired
//     private StartupImplement startupService;

//     @Autowired
//     private InvestorService investorService;

//     // 🔹 Dashboard
//     @GetMapping("/dashboard")
//     public String dashboard() {
//         return "startup-dashboard";  // startup-dashboard.html
//     }

//     // 🔹 Home
//     @GetMapping("/home")
//     public String home() {
//         return "startup-home";  // startup-home.html
//     }

//     // 🔹 Profile
//     @GetMapping("/profile")
//     public String profile() {
//         return "startup-profile";  // startup-profile.html
//     }

//     // 🔹 Edit Profile
//     @GetMapping("/edit-profile")
//     public String editProfile() {
//         return "startup-editprofile";  // startup-editprofile.html
//     }

//     // 🔹 Pitch Deck page
//     @GetMapping("/pitch")
//     public String pitchPage() {
//         return "startup-pitch";  // startup-pitch.html
//     }

//     // 🔹 Handle Pitch Submission
//     @PostMapping("/pitch")
//     public String submitPitch(@ModelAttribute Pitch entity, HttpSession session) {
//         startupService.submitPitch(entity, session);
//         return "redirect:/startup/dashboard";
//     }

//     // 🔹 Investors Info
//     @GetMapping("/investors")
//     public String investors(Model model) {
//         List<Investor> investors = investorService.getAllInvestors();
//         model.addAttribute("investors", investors);
//         return "startup-investors";  // startup-investors.html
//     }

//     // 🔹 Upload Idea
//     @GetMapping("/idea")
//     public String ideaPage() {
//         return "startup-idea";  // startup-idea.html
//     }
// }
            