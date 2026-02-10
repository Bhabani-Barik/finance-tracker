package com.financetrack.serviceImpl;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financetrack.dto.request.UserRequestDto;
import com.financetrack.entity.User;
import com.financetrack.repository.UserRepository;
import com.financetrack.service.UserRegisterService;

@Service
public class UserRegisterServiceImpl implements UserRegisterService {
	
	@Autowired
	private UserRepository repo;

	@Override
	public User insertUserRegister(UserRequestDto userRequestDto) {
		User user = new User();

		try {
			user.setFirstName(userRequestDto.getFirstName());
			user.setLastName(userRequestDto.getLastName());
			user.setEmail(userRequestDto.getEmail());
			user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
			user.setContactId(userRequestDto.getContactId());
			repo.save(user);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;
	}

	@Override
	public User checkUserDetails(UserRequestDto userRequestDto) {

		User findbyEmail = repo.findByEmail(userRequestDto.getEmail());

		// Decoding the Password
		if (findbyEmail != null) {

			String decode = new String(Base64.getDecoder().decode(findbyEmail.getPassword()));

			if (decode.equals(userRequestDto.getPassword())) {

				return findbyEmail;
			}

		}
		return findbyEmail;
	}

}
