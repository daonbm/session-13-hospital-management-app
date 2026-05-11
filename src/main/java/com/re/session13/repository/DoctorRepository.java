package com.re.session13.repository;

import com.re.session13.entity.Doctor;

import java.util.List;

public interface DoctorRepository {
    List<Doctor> findAll();
    Doctor findById(Long id);
}
