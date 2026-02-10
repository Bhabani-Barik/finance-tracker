package com.financetrack.service;

import com.financetrack.dto.request.UserRequestDto;
import com.financetrack.entity.User;

public interface UserRegisterService {
	public User insertUserRegister(UserRequestDto userRequestDto);

	public User checkUserDetails(UserRequestDto userRequestDto);
 

}
