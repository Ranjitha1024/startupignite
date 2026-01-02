package com.startup.startupignite.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.startup.startupignite.StartUPEntity.Investor;

@Repository
public interface InvestorRepository extends JpaRepository<Investor, Long> {
}