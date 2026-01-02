package com.startup.startupignite.service.implementation;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.startup.startupignite.Repository.UserRepository;
import com.startup.startupignite.StartUPEntity.User;
import java.util.List;


@Service
public class AdminService {

    private final UserRepository userRepository;

    public AdminService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Fetch all startups
    public List<User> getAllStartups() {
        return userRepository.findByRole("STARTUP");
    }

    // Fetch all investors
    public List<User> getAllInvestors() {
        return userRepository.findByRole("INVESTOR");
    }

    // Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Add or update user
    public void saveUser(User user, MultipartFile logoFile) {
        if (logoFile != null && !logoFile.isEmpty()) {
            // Save logo somewhere and set path
            user.setLogo("/images/" + logoFile.getOriginalFilename());
        }
        userRepository.save(user);
    }

    // Delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Dashboard stats
    public long countStartups() {
        return getAllStartups().size();
    }

    public long countInvestors() {
        return getAllInvestors().size();
    }

    public long countPendingApprovals() {
        return getAllStartups().stream().filter(s -> s.getRole() != null && s.getRole().equals("PENDING")).count();
    }
}