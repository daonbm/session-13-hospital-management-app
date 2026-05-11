package com.re.session13.repository.impl;

import com.re.session13.entity.Doctor;
import com.re.session13.repository.DoctorRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DoctorRepositoryImpl implements DoctorRepository {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<Doctor> findAll() {
        return getSession().createQuery("FROM Doctor", Doctor.class).getResultList();
    }

    @Override
    public Doctor findById(Long id) {
        return getSession().find(Doctor.class, id);
    }
}
