package com.tbs.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tbs.dto.auth.AuthResponse;
import com.tbs.dto.auth.LoginRequest;
import com.tbs.dto.auth.RegisterRequest;
import com.tbs.entities.User;
import com.tbs.enums.Role;
import com.tbs.repository.UserRepository;
import com.tbs.security.CustomUserDetails;
import com.tbs.security.JwtService;
import com.tbs.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtService jwtService;

	@Override
	public String register(RegisterRequest request) {

		if (userRepo.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists!");
		}

		if (userRepo.existsByMobile(request.getMobile())) {
			throw new RuntimeException("Mobile number already exists!");
		}

		User user = new User();

		user.setFullName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setMobile(request.getMobile());

		// encrypt password
		user.setPassword(passwordEncoder.encode(request.getPassword()));

		if (request.getUserRole() == null) {
			user.setUserRole(Role.CUSTOMER);
		} else {

			if (request.getUserRole() == Role.ADMIN) {
				throw new RuntimeException("Admin registration not allowed");
			}

			user.setUserRole(request.getUserRole());
		}

		userRepo.save(user);

		return "User Registered Successfully";
	}

	@Override
	public AuthResponse login(LoginRequest request) {

		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

		User user = userRepo.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));

		String token = jwtService.generateToken(new CustomUserDetails(user));

		return new AuthResponse(token, user.getUserRole().name(), "Login Successful");
	}
	
	

}