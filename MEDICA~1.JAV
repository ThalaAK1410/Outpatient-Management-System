package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.model.Patient;
import java.util.List;

public interface MedicalRecordService {
    MedicalRecord addMedicalRecord(MedicalRecord record);
    MedicalRecord updateMedicalRecord(Long id, MedicalRecord record);
    MedicalRecord getMedicalRecordById(Long id);
    List<MedicalRecord> getRecordsByPatient(Patient patient);
}

