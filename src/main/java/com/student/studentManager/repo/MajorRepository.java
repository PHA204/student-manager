package com.student.studentManager.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.studentManager.entity.Major;

@Repository
public interface MajorRepository extends JpaRepository<Major, Long> {
}