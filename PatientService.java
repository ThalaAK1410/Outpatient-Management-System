package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import java.util.List;

public interface PatientService {
    Patient addPatient(Patient patient);
    Patient updatePatient(Long id, Patient patient);
    Patient getPatientById(Long id);
    List<Patient> getAllPatients();
}

