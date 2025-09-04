package com.co.jju.login.service;

import com.co.jju.login.dto.LoginRequestDto;
import com.co.jju.login.dto.SignupRequestDto;

public interface LoginService {
    boolean processLogin(LoginRequestDto dto);
    void processSignup(SignupRequestDto dto);
}
