package com.startup.startupignite.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    @Size(min = 3, max = 30, message = "*Enter between 3 to 30 characters")
    private String name;
    @Email(message = "*Please provide a valid Email")
    @NotEmpty(message = "*It is Required Field")
    private String email;
    @DecimalMin(value = "6000000000", message = "*Enter proper Mobile number")
    @DecimalMax(value = "9999999999", message = "*Enter proper Mobile number")
    @NotNull(message = "*It is Required Field")
    
    private Long mobile; 
    @NotEmpty(message = "*It is required field")
    private String role; 
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", 
             message = "*Enter atleast 8 characters containing uppercase, lowercase, number and special character")
    private String password;
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", 
             message = "*Enter atleast 8 characters containing uppercase, lowercase, number and special character")
    private String confirmPassword;
    @AssertTrue(message = "*Check terms and continue")
    private boolean terms;
 
}









// package com.startup.startupignite.dto;

// import jakarta.validation.constraints.AssertTrue;
// import jakarta.validation.constraints.DecimalMax;
// import jakarta.validation.constraints.DecimalMin;
// import jakarta.validation.constraints.Email;
// import jakarta.validation.constraints.NotEmpty;
// import jakarta.validation.constraints.Pattern;
// import jakarta.validation.constraints.Size;
// import lombok.Getter;
// import lombok.Setter;

// @Getter
// @Setter
// public class UserDto {
//     @Size(min = 3, max = 20, message = "*Name must be between 3 and 20 characters")
//     private String name;
//     @Email(message = "*Please provide a valid Email")
//     @NotEmpty(message = "*It is required field")
//     private String email;
//     @DecimalMin(value = "6000000000", message = "*Enter proper Mobile number")
//     @DecimalMax(value = "9999999999", message = "*Enter proper Mobile number")
//     @NotEmpty(message = "*It is required field")
//     private Long mobile;
//     @NotEmpty(message = "*It is required field")
//     private String role ; 
//     @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", 
//              message = "*Password must be at least 8 characters long, contain at least one uppercase letter, one lowercase letter, one digit, and one special character")
//     private String password;
//     @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", 
//              message = "*Password must be at least 8 characters long, contain at least one uppercase letter, one lowercase letter, one digit, and one special character")
//     private String confirmPassword;
//     @AssertTrue(message = "*You must accept the terms and conditions")
//     private boolean terms;


// }
