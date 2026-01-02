package com.startup.startupignite.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.startup.startupignite.StartUPEntity.User;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(String role); // role = "STARTUP" or "INVESTOR"
}
