package com.startup.startupignite.service.implementation;

import org.springframework.ui.ModelMap;

import jakarta.servlet.http.HttpSession;

public interface InvestorImplement {

    void findRecord(ModelMap map);

    void loadInvestorHome(HttpSession session, ModelMap map);

    void loadInvestment(ModelMap map);

}
