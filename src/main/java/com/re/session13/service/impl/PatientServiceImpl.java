package com.re.session13.service.impl;

import com.re.session13.entity.Patient;
import com.re.session13.repository.PatientRepository;
import com.re.session13.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAllPatients();
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalPatientCount() {
        return patientRepository.countTotalPatients();
    }

    @Override
    @Transactional
    public void savePatient(Patient patient) {
        if (patient.getFullName() != null && !patient.getFullName().isEmpty()) {
            patientRepository.savePatient(patient);
        }
    }
}
