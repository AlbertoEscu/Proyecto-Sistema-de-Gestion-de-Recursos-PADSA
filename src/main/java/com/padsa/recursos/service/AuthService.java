package com.padsa.recursos.service;

import com.padsa.recursos.dto.LoginRequestDTO;
import com.padsa.recursos.dto.LoginResponseDTO;

public interface AuthService {

    LoginResponseDTO login(LoginRequestDTO request);
}
