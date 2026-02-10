package com.financetrack.service;

import com.financetrack.dto.request.ExpenseRequest;
import com.financetrack.entity.ExpenseEntity;

public interface ExpenseService {
	
	public ExpenseEntity addExpense(Long userId, ExpenseRequest request);

	public ExpenseEntity updateExpense(Long expenseId, ExpenseRequest request);

	public boolean deleteExpense(Long expenseId);
}
