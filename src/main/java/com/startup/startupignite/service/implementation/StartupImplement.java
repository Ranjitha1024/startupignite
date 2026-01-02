package com.startup.startupignite.service.implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.startup.startupignite.Repository.PitchRepository;
import com.startup.startupignite.Repository.StartUpRepository;
import com.startup.startupignite.StartUPEntity.Pitch;
import com.startup.startupignite.StartUPEntity.User;

import jakarta.servlet.http.HttpSession;

@Service
public class StartupImplement implements StartupService {

    @Autowired
    private PitchRepository pitchRepository;

    @Override
    public void submitPitch(Pitch entity, HttpSession session) {
        pitchRepository.save(entity);
    }

     @Autowired
    private StartUpRepository startUpRepository;

    // fetch current logged-in startup from session
    public User getCurrentStartup(HttpSession session) {
        Long startupId = (Long) session.getAttribute("startupId");
        if (startupId != null) {
            return startUpRepository.findById(startupId).orElse(null);
        }
        return null;
    }

    // update profile
    public void updateProfile(User updatedUser, HttpSession session) {
        Long startupId = (Long) session.getAttribute("startupId");
        if (startupId != null) {
            User existing = startUpRepository.findById(startupId).orElse(null);
            if (existing != null) {
                existing.setCompany(updatedUser.getCompany());
                existing.setTagline(updatedUser.getTagline());
                existing.setDescription(updatedUser.getDescription());
                existing.setIndustry(updatedUser.getIndustry());
                existing.setStage(updatedUser.getStage());
                existing.setFunding(updatedUser.getFunding());
                existing.setTeamSize(updatedUser.getTeamSize());
                existing.setWebsite(updatedUser.getWebsite());
                existing.setLocation(updatedUser.getLocation());
                existing.setLogo(updatedUser.getLogo());
                // update common fields if needed
                existing.setName(updatedUser.getName());
                existing.setEmail(updatedUser.getEmail());
                existing.setMobile(updatedUser.getMobile());

                startUpRepository.save(existing);
                session.setAttribute("startup", existing); // update session
            }
        }
    }
}
