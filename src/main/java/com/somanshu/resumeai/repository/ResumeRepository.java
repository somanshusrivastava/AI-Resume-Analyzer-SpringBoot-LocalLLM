package com.somanshu.resumeai.repository;


import com.somanshu.resumeai.model.ResumeAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<ResumeAnalysis, Long> {
}
