package com.financetrack.dto.request;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseRequest {
	private Long userId;
	private Double amount;
	private String category;
	private String description;
	private LocalDateTime expenseDate;
}
