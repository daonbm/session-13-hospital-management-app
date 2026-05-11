package com.re.session13.repository.impl;

import com.re.session13.entity.Patient;
import com.re.session13.repository.PatientRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class PatientRepositoryImpl implements PatientRepository {

    @Autowired
    private SessionFactory sessionFactory;

    protected Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<Patient> findAllPatients() {
        String hql = "FROM Patient p JOIN FETCH p.doctor";
        return getSession().createQuery(hql, Patient.class).list();
    }

    @Override
    public long countTotalPatients() {
        String sql = "SELECT count(*) FROM patients";
        return ((Number) getSession().createNativeQuery(sql)
                                     .uniqueResult()).longValue();
    }

    public void savePatient(Patient patient) {
        getSession().merge(patient);
    }
}
