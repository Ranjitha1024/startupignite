package com.startup.startupignite.helper;

import java.io.UnsupportedEncodingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.startup.startupignite.dto.UserDto;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailHelper {

    @Autowired
    JavaMailSender mailSender;

    @Autowired
    TemplateEngine templateEngine;

@Value("${spring.mail.username}")
String fromEmail;

    public void sendOtp(int otp, UserDto userDto){
      MimeMessage message=mailSender.createMimeMessage();
      MimeMessageHelper helper=new MimeMessageHelper(message);

      try{
      helper.setTo(userDto.getEmail());
      helper.setFrom(fromEmail,"MyREGLOG APP");
      helper.setSubject("otp verification");
      Context context = new Context();
      context.setVariable("otp", otp);
      context.setVariable("username", userDto.getName());
      String body=templateEngine.process("email-template.html", context);
      helper.setText(body, true);
      mailSender.send(message);
      }catch(MessagingException | UnsupportedEncodingException e){
        System.out.println(otp);
        System.out.println("Not able to send otp");
      }
    }

   
}
