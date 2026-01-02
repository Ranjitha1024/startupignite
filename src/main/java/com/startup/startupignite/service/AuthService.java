package com.startup.startupignite.service;

import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;

import com.startup.startupignite.StartUPEntity.User;
import com.startup.startupignite.dto.UserDto;

import jakarta.servlet.http.HttpSession;

public interface AuthService {

    String register(UserDto userDto, BindingResult result, HttpSession session);

    String loadRegister(UserDto userDto, ModelMap map);

    String confirmOtp(int otp, HttpSession session);

    String login(String user, String password);

    User getLoggedInUser(HttpSession session);

    User getLoggedInAdmin(HttpSession session);

    String logout(HttpSession session);

    Object getLoggedInInvestor(HttpSession session);

    String login(String user, String password, HttpSession session);



}
