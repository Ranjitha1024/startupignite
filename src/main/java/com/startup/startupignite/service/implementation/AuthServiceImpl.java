package com.startup.startupignite.service.implementation;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;

import com.startup.startupignite.Repository.StartUpRepository;
import com.startup.startupignite.StartUPEntity.AES;
import com.startup.startupignite.StartUPEntity.User;
import com.startup.startupignite.dto.Role;
import com.startup.startupignite.dto.UserDto;
import com.startup.startupignite.helper.EmailHelper;
import com.startup.startupignite.service.AuthService;

import jakarta.servlet.http.HttpSession;


//https://temp-mail.org/en/
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    StartUpRepository startUpRepository;

    @Autowired
    EmailHelper emailHelper;

    private static final String AES_SECRET_KEY = "MySecretAESKey@123";

    @Override
    public String loadRegister(UserDto userDto, ModelMap map) {
        map.put("userDto", userDto);
        return "register.html";
    }

    @Override
    public String register(UserDto userDto, BindingResult result, HttpSession session) {
        
        if (!userDto.getPassword().equals(userDto.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "error.confirmPassword", "* Password and confirmPassword should be matching");
        }

        if (startUpRepository.existsByEmail(userDto.getEmail())) {
            result.rejectValue("email", "error.email", "*Email already exists");
        }

        if (startUpRepository.existsByMobile(userDto.getMobile())) {
            result.rejectValue("mobile", "error.mobile", "*Mobile number already exists");
        }

        if (result.hasErrors()) {
            return "register.html";
        } else {
            int otp = generateOtp();
            System.out.println("Generated OTP: " + otp);
            emailHelper.sendOtp(otp, userDto);
            session.setAttribute("otp", otp);
            session.setAttribute("userDto", userDto);
            return "redirect:/otp";
        }
    }

    private int generateOtp() {
        return new Random().nextInt(900000) + 100000;
    }

    @Override
    public String confirmOtp(int otp, HttpSession session) {
        System.out.println("Session OTP: " + session.getAttribute("otp"));
        System.out.println("Entered OTP: " + otp);
        System.out.println("UserDto in session: " + session.getAttribute("userDto"));

        Integer genOtp = (Integer) session.getAttribute("otp");
        UserDto dto = (UserDto) session.getAttribute("userDto");

        if (genOtp == null || dto == null) {
            session.setAttribute("fail", "Session expired or invalid OTP");
            return "redirect:/otp";
        }

        if (genOtp == otp) {
            User user = new User();
            user.setName(dto.getName());
            user.setEmail(dto.getEmail());
            user.setMobile(dto.getMobile());
            user.setPassword(AES.encrypt(dto.getPassword(), AES_SECRET_KEY));

            try {
                user.setRole(Role.valueOf(dto.getRole().toUpperCase()));
            } catch (IllegalArgumentException e) {
                session.setAttribute("fail", "Invalid role.");
                return "redirect:/register";
            }

            startUpRepository.save(user);
            session.setAttribute("user", user);
            session.removeAttribute("otp");
            session.removeAttribute("userDto");

            return redirectToRoleHome(user.getRole());
        } else {
            session.setAttribute("fail", "Invalid OTP, Try Again");
            return "redirect:/otp";
        }
    }

    @Override
    public String login(String user, String password, HttpSession session) {
        User u = null;

        try {
            Long mobile = Long.parseLong(user);
            u = startUpRepository.findByMobile(mobile);
        } catch (NumberFormatException e) {
            u = startUpRepository.findByEmail(user);
        }

        if (u == null) {
            session.setAttribute("fail", "User not found");
            return "redirect:/login";
        }

        String decrypted = AES.decrypt(u.getPassword(), AES_SECRET_KEY);

        if (decrypted != null && decrypted.equals(password)) {
            session.setAttribute("user", u);
            return redirectToRoleHome(u.getRole());
        } else {
            session.setAttribute("fail", "Invalid credentials");
            return "redirect:/login";
        }
    }

    private String redirectToRoleHome(Role role) {
        switch (role) {
            case ADMIN:
                return "redirect:/admin/admin-home";
            case STARTUP:
                return "redirect:/startup/startup-home";
            case INVESTOR:
                return "redirect:/investor/investor-home";
            default:
                return "redirect:/login";
        }
    }

    @Override
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @Override
    public User getLoggedInUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null && user.getRole() == Role.STARTUP) {
            return user;
        }
        return null;
    }

    @Override
    public User getLoggedInAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null && user.getRole() == Role.ADMIN) {
            return user;
        }
        return null;
    }

    @Override
    public User getLoggedInInvestor(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null && user.getRole() == Role.INVESTOR) {
            return user;
        }
        return null;
    }
@Override
public String login(String user, String password) {
    User u = null;

    try {
        // Try to parse as mobile
        Long mobile = Long.parseLong(user);
        u = startUpRepository.findByMobile(mobile);
    } catch (NumberFormatException e) {
        // If not mobile, try as email
        u = startUpRepository.findByEmail(user);
    }

    if (u == null) {
        return "redirect:/login?error=notfound";
    }

    // Decrypt the stored password
    String decryptedPassword = AES.decrypt(u.getPassword(), "MySecretAESKey@123");

    if (decryptedPassword != null && decryptedPassword.equals(password)) {
        // Login success – set role-based redirection
        switch (u.getRole()) {
            case ADMIN:
                return "redirect:/admin/admin-home";
            case STARTUP:
                return "redirect:/startup/startup-home";
            case INVESTOR:
                return "redirect:/investor/investor-home";
            default:
                return "redirect:/login?error=invalidrole";
        }
    } else {
        // Invalid password
        return "redirect:/login?error=wrongpassword";
    }
}

    

}
