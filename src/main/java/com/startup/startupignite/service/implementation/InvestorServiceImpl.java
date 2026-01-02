package com.startup.startupignite.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;

import com.startup.startupignite.Repository.StartUpRepository;
import com.startup.startupignite.StartUPEntity.User;

import jakarta.servlet.http.HttpSession;


@Service
public class InvestorServiceImpl implements InvestorImplement {

    @Autowired
    private StartUpRepository startUpRepository;

    @Override
    public void findRecord(ModelMap map) {
        // Get all startups from DB
        List<User> startups = startUpRepository.findAll();
        map.put("startups", startups); // ✅ pass the list, not a string
    }

    @Override
    public void loadInvestorHome(HttpSession session, ModelMap map) {
    String name = "Investor";
    if (session.getAttribute("loggedInUser") != null) {
        // assuming session stores the Investor object as loggedInUser
        Object obj = session.getAttribute("loggedInUser");
        if (obj instanceof com.startup.startupignite.StartUPEntity.Investor inv) {
            name = inv.getName();
        }
    }
    map.put("investorName", name);
}


    @Override
    public void loadInvestment(ModelMap map) {
        map.put("investments", "List of investment options");
    }
}