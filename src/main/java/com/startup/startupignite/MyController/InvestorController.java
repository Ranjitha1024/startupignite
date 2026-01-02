package com.startup.startupignite.MyController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.startup.startupignite.service.AuthService;
import com.startup.startupignite.service.implementation.InvestorImplement;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/investor")
public class InvestorController {

    @Autowired
    private AuthService startupService;

    @Autowired
    private InvestorImplement investorImplement;

    @GetMapping("/home")
    public String loadhome(HttpSession session, ModelMap map) {
    // Populate investor welcome data
    investorImplement.loadInvestorHome(session, map);

    // Populate startups list
    investorImplement.findRecord(map);

    // Optionally, you can add totalInvested and activeInvestments if you have them
    map.put("totalInvested", 0);
    map.put("activeInvestments", 0);

    return "investor-home";
}


    @GetMapping("/view")
    public String loadView(ModelMap map) {
        investorImplement.findRecord(map);
        return "startup-view";
    }

    @GetMapping("/investment")
    public String loadInvestment(ModelMap map) {
    investorImplement.loadInvestment(map); // ✅ now works correctly
    return "investment";
    }


    @GetMapping("/profile")
    public String loadProfile(HttpSession session, ModelMap map) {
        map.put("investor", startupService.getLoggedInInvestor(session));
        return "inve-profile";
    }

    @GetMapping("/edit")
    public String loadEditProfile(HttpSession session, ModelMap map) {
        map.put("investor", startupService.getLoggedInInvestor(session));
        return "inv-editprofile";
    }
}
