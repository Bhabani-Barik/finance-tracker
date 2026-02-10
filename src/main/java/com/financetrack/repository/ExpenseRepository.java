package com.financetrack.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.financetrack.entity.ExpenseEntity;

@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseEntity, Long> {
	public List<ExpenseEntity> findByUserId(Long userId);

	public List<ExpenseEntity> findByUserIdAndExpenseDateBetween(Long userId, LocalDate start, LocalDate end);
}
