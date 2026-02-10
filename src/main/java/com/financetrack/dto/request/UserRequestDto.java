package com.financetrack.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {
	
	private String firstName;
	
	private String lastName;
	
	@NotBlank(message="email cannot be blank")
	//@Schema(description="email", example="example@gmail.com") // swagger annotation
	@Column(name="email")
	private String email;
	
	@NotBlank(message = "password cannot be blank")
	//@Schema(description = "password",example = "enter the password")
	@Column(name="password")
	private String password;
	
	private Long contactId;

}
