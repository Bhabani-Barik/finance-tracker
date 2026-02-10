package com.financetrack.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financetrack.dto.request.UserRequestDto;
import com.financetrack.dto.response.ResponseMessage;
import com.financetrack.entity.User;
import com.financetrack.service.UserRegisterService;
import com.financetrack.utility.Constants;

@RestController
@RequestMapping("api/user")
public class UserRegisterController {

	@Autowired
	private UserRegisterService userRegisterService;

	@PostMapping("/register")
	public ResponseEntity<ResponseMessage> createUser(@RequestBody UserRequestDto userRequestDto) {
		try {
			if (userRequestDto.getEmail() == null || userRequestDto.getEmail().isEmpty()
					|| userRequestDto.getPassword() == null || userRequestDto.getPassword().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and passowrd cannot be empty"));
			}

			User userRegistration = userRegisterService.insertUserRegister(userRequestDto);

			if (userRegistration != null) {

				return ResponseEntity.status(HttpStatus.CREATED)
						.body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
								"User registered successfully", userRegistration));
			} else {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
								"User Register Failed", userRegistration));

			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}

	@PostMapping("/login")
	public ResponseEntity<ResponseMessage> checkLogin(@RequestBody UserRequestDto userRequestDto) {
		try {
			if (userRequestDto.getEmail() == null || userRequestDto.getEmail().isEmpty()
					|| userRequestDto.getPassword() == null || userRequestDto.getPassword().isEmpty()) {

				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
						"email and passowrd cannot be empty"));

			}
			User checkUserDetails = userRegisterService.checkUserDetails(userRequestDto);

			if (checkUserDetails != null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
						"Login successfully", checkUserDetails));

			} else {

				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
						"Invalid creditials...!"));

			}
		} catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
					"Internal server error"));

		}
	}

}
