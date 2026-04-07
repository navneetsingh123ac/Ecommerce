package com.example.myEcommerce.service;

import com.example.myEcommerce.payload.AuthenticationResult;
import com.example.myEcommerce.security.request.LoginRequest;
import com.example.myEcommerce.security.request.SignUpRequest;
import com.example.myEcommerce.security.response.MessageResponse;
import com.example.myEcommerce.security.response.UserInfoResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {

    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(SignUpRequest signUpRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();


}

