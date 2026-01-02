package com.startup.startupignite.service.implementation;

import com.startup.startupignite.StartUPEntity.Pitch;

import jakarta.servlet.http.HttpSession;

public interface StartupService {
  void submitPitch(Pitch entity, HttpSession session);
}
