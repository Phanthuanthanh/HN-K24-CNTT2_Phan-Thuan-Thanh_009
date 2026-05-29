package com.example.hn_ks24_cntt2_phanthuanthanh.service;

import com.example.hn_ks24_cntt2_phanthuanthanh.dto.PatientCreateRequest;
import com.example.hn_ks24_cntt2_phanthuanthanh.dto.PatientPatchRequest;
import com.example.hn_ks24_cntt2_phanthuanthanh.dto.PatientResponse;
import com.example.hn_ks24_cntt2_phanthuanthanh.dto.PatientUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PatientService {
    PatientResponse createPatient(PatientCreateRequest request);

    Page<PatientResponse> getPatients(String keyword, Pageable pageable);

    PatientResponse getPatientById(Long id);

    PatientResponse updatePatient(Long id, PatientUpdateRequest request);

    PatientResponse patchPatient(Long id, PatientPatchRequest request);

    void deletePatient(Long id);
}

