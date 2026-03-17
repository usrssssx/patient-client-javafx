package com.client.model;

import java.time.LocalDate;

public class Patient {

    private Long id;
    private String name;
    private LocalDate birthDate;
    private String diagnosis;

    public Patient() {
    }

    public Patient(Long id, String name, LocalDate birthDate, String diagnosis) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.diagnosis = diagnosis;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    
    @Override
    public String toString() {
        return name;
    }
}
