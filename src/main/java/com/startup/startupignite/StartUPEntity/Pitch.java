package com.startup.startupignite.StartUPEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pitch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String companyName;

    @Lob
    private String problem;

    @Lob
    private String solution;

    @Lob
    private String market;

    @Lob
    private String businessModel;

    @Lob
    private String team;

    @Lob
    private String financialsAndAsk;

    // File paths for uploaded files
    private String logoPath;        // for company logo (optional)
    private String slideDeckPath;   // for pitch deck PDF (optional)

    // Optional: timestamps
    private String submittedAt;

}

