package com.HRMS.repository;

import com.HRMS.entity.Leave;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository extends JpaRepository<Leave, Long> {
	 List<Leave> findByEmployee_Id(Long employeeId);
}