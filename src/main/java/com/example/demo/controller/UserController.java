package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.LogoutResponse;
import com.example.demo.dto.ProfileResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.RegisterResponse;
import com.example.demo.dto.UpdateProfileRequest;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
	
	@PostMapping("/register")
    public RegisterResponse register(
          @Valid  @RequestBody RegisterRequest request) {

        userService.register(request);

        return new RegisterResponse("User Registered Successfully");

    }
	@PostMapping("/login")
	public LoginResponse login(@Valid @RequestBody LoginRequest request) {

	    return userService.login(request);
	    
	   

}
	@GetMapping("/profile")
		public ProfileResponse getProfile() {
		  Authentication authentication =
		            SecurityContextHolder.getContext().getAuthentication();

		    Long userId = (Long) authentication.getPrincipal();

		    return userService.getProfile(userId);
		
		
		
	}
	@PostMapping("/logout")
		public LogoutResponse logout(@RequestHeader("session-id") String sessionId) {
			userService.logout(sessionId);
			return new LogoutResponse("Logout Successfully");
		}
	
	@PutMapping("/profile")
		public RegisterResponse updateprof(@Valid @RequestBody UpdateProfileRequest request) {
			
		Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    Long userId = (Long) authentication.getPrincipal();
	    
	    userService.updateProfile(userId, request);

	    return new RegisterResponse("Profile Updated Successfully");
		
	}
		
	}
	
	
	

