package com.financetrack.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.financetrack.dto.request.ExpenseRequest;
import com.financetrack.dto.response.ResponseMessage;
import com.financetrack.entity.ExpenseEntity;
import com.financetrack.service.ExpenseService;
import com.financetrack.utility.Constants;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

	@Autowired
	private ExpenseService expenseService;

	@PostMapping("/add")
	public ResponseEntity<ResponseMessage> addExpense(@RequestParam Long userId, @RequestBody ExpenseRequest request) {
		try {
			ExpenseEntity expense = expenseService.addExpense(userId, request);

			if (expense != null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(
						HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Expense added successfully", expense));
			} else {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Something went wrong", expense));

			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}

	}

	@PutMapping("/upadte/{expenseId}")
	public ResponseEntity<ResponseMessage> custmerUpdates(@PathVariable Long expenseId,
			@RequestBody ExpenseRequest request) {

		try {

			ExpenseEntity updateExpense = expenseService.updateExpense(expenseId, request);

			if (updateExpense != null) {

				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
						"updated successfully", updateExpense));

			} else {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
						"custmer updated successfully", updateExpense));

			}
		} catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE,
					"Internal server error"));
		}
	}
	
	@DeleteMapping("/upadte/{expenseId}")
	public ResponseEntity<ResponseMessage> custmerUpdates(@PathVariable Long expenseId) {

		try {


			if (expenseService.deleteExpense(expenseId)) {

				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
						"updated successfully"));

			} else {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
						"custmer updated successfully"));

			}
		} catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE,
					"Internal server error"));
		}
	}

}
