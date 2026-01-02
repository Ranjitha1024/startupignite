package com.startup.startupignite.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.startup.startupignite.StartUPEntity.User;

public interface StartUpRepository extends JpaRepository<User, Long> {


    boolean existsByEmail(String email);
    boolean existsByMobile(Long mobile);
    User findByMobile(Long mobile);
    User findByEmail(String email);
    
}
  