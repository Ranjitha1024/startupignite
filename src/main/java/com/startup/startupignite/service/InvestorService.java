package com.startup.startupignite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.startup.startupignite.Repository.InvestorRepository;
import com.startup.startupignite.StartUPEntity.Investor;

@Service
public class InvestorService {
    @Autowired
    private InvestorRepository investorRepository;

    public List<Investor> getAllInvestors() {
        return investorRepository.findAll();
    }
}
