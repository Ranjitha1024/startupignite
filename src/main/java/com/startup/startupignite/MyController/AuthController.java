package com.startup.startupignite.MyController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.startup.startupignite.dto.UserDto;
import com.startup.startupignite.service.AuthService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class AuthController {

@Autowired
AuthService authService;

@GetMapping("/")
public String loadMain() {
    return "main"; // Assuming main.html is the home page
}

@GetMapping("/otp")
public String loadOtp() {
    return "otp.html"; // Load the OTP verification page    
}

@PostMapping("/otp")
public String verifyOtp(@RequestParam int otp,HttpSession session) {
    return authService.confirmOtp(otp,session); // Handle OTP verification
}


@GetMapping("/register")
public String loadRegister(UserDto userDto,ModelMap map) {
 return authService.loadRegister(userDto, map); // Load the registration page with the userDto
}

@PostMapping("/register")
public String register(@ModelAttribute @Valid UserDto userDto, BindingResult result,HttpSession session) {
    return authService.register(userDto,result ,session);
}

@GetMapping("/login")
public String loadLogin() {
    return "login"; 
} 

@PostMapping("/login")
public String login(@RequestParam("user") String user, 
                    @RequestParam("password") String password,
                    HttpSession session) {
    return authService.login(user, password, session);
}


@GetMapping("/startup/startup-home")
public String startupHome() {
    return "startup-home";
}

@GetMapping("/investor/investor-home")
public String investorHome() {
    return "investor-home";
}

@GetMapping("/admin/admin-home")
public String adminHome() {
    return "admin-home";
}

@GetMapping("/logout")
public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/login";
}

@PostMapping("/logout")
public String handleLogout(HttpSession session) {
    session.invalidate();
    return "redirect:/login?logout=success";
}

@GetMapping("/loginInvestor")
public String showInvestorLoginPage() {
    return "loginInvestor"; // will map to loginInvestor.html
}

@PostMapping("/loginInvestor")
public String loginInvestor(@RequestParam("user") String user, 
                            @RequestParam("password") String password,
                            HttpSession session) {
    // Your login logic here
    return "redirect:/investor/investor-home"; // or error page
}

}  