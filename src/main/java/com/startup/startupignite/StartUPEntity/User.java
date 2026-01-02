package com.startup.startupignite.StartUPEntity;

import com.startup.startupignite.dto.Role;
import com.startup.startupignite.dto.UserDto;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private Long mobile;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role; // Assuming role is a String, you can change it to an enum if needed
    
    // ✅ Startup-specific fields
    private String company;
    private String tagline;
    private String description;
    private String industry;
    private String stage;
    private String funding;
    private Integer teamSize;
    private String website;
    private String location;
    private String logo;


    public User(UserDto dto) {
        if (dto == null) throw new IllegalArgumentException("UserDto cannot be null");
        this.name = dto.getName();
        this.email = dto.getEmail();
        this.mobile = dto.getMobile();
        this.role = Role.valueOf(dto.getRole().toUpperCase());
        this.password = AES.encrypt(dto.getPassword(),"MySecretAESKey@123");
        
    }
}
