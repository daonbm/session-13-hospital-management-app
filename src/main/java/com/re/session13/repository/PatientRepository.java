package com.re.session13.repository;

import com.re.session13.entity.Patient;

import java.util.List;

public interface PatientRepository {
    List<Patient> findAllPatients();
    long countTotalPatients();
    void savePatient(Patient patient);
}
