package com.polytechnic.cms.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer slNo;
    
    @Column(unique = true, nullable = false)
    private String regNumber;
    
    private String name;
    private String phoneNumber;

    // Maths
    private String mathsCo1;
    private String mathsCo2;
    private String mathsTotal;
    private String mathsAtt;

    // English
    private String englishCo1;
    private String englishTotal;
    private String englishAtt;

    // CAEG
    private String caegCo1;
    private String caegCo2;
    private String caegTotal;
    private String caegAtt;

    // Python
    private String pythonCo1;
    private String pythonCo2;
    private String pythonTotal;
    private String pythonAtt;

    private String remarks;
}
