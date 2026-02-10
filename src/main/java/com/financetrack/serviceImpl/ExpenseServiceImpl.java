package com.financetrack.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financetrack.dto.request.ExpenseRequest;
import com.financetrack.entity.ExpenseEntity;
import com.financetrack.entity.User;
import com.financetrack.exception.ResourceNotFoundException;
import com.financetrack.repository.ExpenseRepository;
import com.financetrack.repository.UserRepository;
import com.financetrack.service.ExpenseService;

@Service
public class ExpenseServiceImpl implements ExpenseService {


	
	@Autowired
	private ExpenseRepository expenseRepository;
	@Autowired
	private UserRepository userRepository;


	@Override
	public ExpenseEntity addExpense(Long userId, ExpenseRequest request) {
		
		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		ExpenseEntity expense = new ExpenseEntity();
		expense.setAmount(request.getAmount());
		expense.setCategory(request.getCategory());
		expense.setDescription(request.getDescription());
		expense.setExpenseDate(request.getExpenseDate());
		expense.setUser(user);

		ExpenseEntity savedExpense = expenseRepository.save(expense);
		
		return savedExpense;

	}


	@Override
	public ExpenseEntity updateExpense(Long expenseId, ExpenseRequest request) {

		ExpenseEntity expense = expenseRepository.findById(expenseId)
				.orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

		expense.setAmount(request.getAmount());
		expense.setCategory(request.getCategory());
		expense.setDescription(request.getDescription());
		expense.setExpenseDate(request.getExpenseDate());
		return expenseRepository.save(expense);
	}

	@Override
	public boolean deleteExpense(Long expenseId) {

		ExpenseEntity expense = expenseRepository.findById(expenseId)
				.orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

		expenseRepository.delete(expense);
		return true;
	}
}
