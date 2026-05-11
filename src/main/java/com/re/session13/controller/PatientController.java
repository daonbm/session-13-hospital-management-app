package com.re.session13.controller;

import com.re.session13.entity.Doctor;
import com.re.session13.entity.Patient;
import com.re.session13.service.DoctorService;
import com.re.session13.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public String getPatientsPage(Model model) {
        List<Patient> patients = patientService.getAllPatients();
        long total = patientService.getTotalPatientCount();

        model.addAttribute("patients", patients);
        model.addAttribute("totalCount", total);
        return "patient/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Patient patient = new Patient();
        patient.setDoctor(new Doctor());

        List<Doctor> doctors = doctorService.getAllDoctors();

        model.addAttribute("patient", patient);
        model.addAttribute("doctors", doctors);
        return "patient/add";
    }

    @PostMapping("/save")
    public String savePatient(@ModelAttribute("patient") Patient patient) {
        patientService.savePatient(patient);
        return "redirect:/patients";
    }
}
