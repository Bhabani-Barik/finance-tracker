package com.financetrack.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseResponse {
	private Long id;
	private Double amount;
	private String category;
	private String description;
	private LocalDateTime expenseDate;
}
