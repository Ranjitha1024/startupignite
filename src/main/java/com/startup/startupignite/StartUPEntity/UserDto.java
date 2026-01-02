package com.startup.startupignite.StartUPEntity;

import java.io.Serializable;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto implements Serializable {
    private static final long serialVersionUID = 1L;


    @Size(min = 3, max = 20, message = "* Name should be 3~20 characters")
    private String name;

    @Email(message = "* Enter a proper email format")
    @NotEmpty(message = "* It is a required field")
    private String email;

    @NotNull(message = "* It is a required field")
    @Min(value = 6000000000L, message = "* Enter proper mobile number")
    @Max(value = 9999999999L, message = "* Enter proper mobile number")
    private Long mobile;

    private String role;

    @Pattern(
        regexp = "^.*(?=.{8,})(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$",
        message = "* Password must contain uppercase, lowercase, number, special char"
    )
    private String password;

    @Pattern(
        regexp = "^.*(?=.{8,})(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$",
        message = "* Confirm Password must match password rules"
    )
    private String confirmPassword;

    @AssertTrue(message = "* Check the terms before continuing")
    private boolean terms;
}

