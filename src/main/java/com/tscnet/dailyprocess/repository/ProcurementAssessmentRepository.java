package com.tscnet.dailyprocess.repository;

import com.tscnet.dailyprocess.model.ProcurementAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProcurementAssessmentRepository extends JpaRepository<ProcurementAssessment, Long> {

    List<ProcurementAssessment> findByBusinessDate(LocalDate businessDate);
}