package com.zest.productapi.service;

import com.zest.productapi.dto.AuthRequest;
import com.zest.productapi.dto.AuthResponse;

public interface AuthService {

    AuthResponse login(AuthRequest request);
}
