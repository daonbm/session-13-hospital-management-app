package com.re.session13.service;

import com.re.session13.entity.Patient;

import java.util.List;

public interface PatientService {
    List<Patient> getAllPatients();
    long getTotalPatientCount();
    void savePatient(Patient patient);
}
