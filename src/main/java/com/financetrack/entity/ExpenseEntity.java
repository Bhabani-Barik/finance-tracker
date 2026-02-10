package com.financetrack.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="expenses")
@Data
@NoArgsConstructor
public class ExpenseEntity {
	
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
	
	@Column(name="amount")
    private Double amount;
	
	@Column(name="category")
    private String category;
	
	@Column(name="description")
    private String description;
	
	@CreationTimestamp
	@Column(name = "createdDate" ,updatable = false)
    private LocalDateTime expenseDate;

	@UpdateTimestamp
	@Column(name = "updatedDate")
	public LocalDateTime updatedDate;
	
    @ManyToOne
    @JoinColumn(name = "user_id", updatable = false)
    private User user;
    
    public ExpenseEntity(Double amount, String category, String description, User user) {
		super();
		this.amount = amount;
		this.category = category;
		this.description = description;
		this.user = user;
	}

}
