package com.startup.startupignite.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.startup.startupignite.StartUPEntity.Pitch;

public interface PitchRepository extends JpaRepository<Pitch, Long> {

}
