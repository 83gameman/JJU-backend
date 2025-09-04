package com.co.jju.login.service;

import com.co.jju.exception.DuplicateUserInfoCheckException;
import com.co.jju.login.dto.LoginRequestDto;
import com.co.jju.login.dto.SignupRequestDto;
import com.co.jju.login.repository.LoginRepository;
import com.co.jju.users.entity.Users;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginServiceImpl implements LoginService {

    private final LoginRepository loginRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginServiceImpl(LoginRepository loginRepository, PasswordEncoder passwordEncoder) {
        this.loginRepository = loginRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean processLogin(LoginRequestDto dto){
        List<Users> usersList = loginRepository.findByUserId(dto.getUserId());

        for (Users user : usersList) {
            boolean match = passwordEncoder.matches(dto.getPassword(), user.getPassword());
            System.out.println("입력값: '" + dto.getPassword() + "'");
            System.out.println("DB 비밀번호: '" + user.getPassword() + "'");
        }

        return usersList.stream()
                .anyMatch(users -> passwordEncoder.matches(dto.getPassword(), users.getPassword()));
    }

    @Override
    public void processSignup(SignupRequestDto dto){

        List<Users> usersListById = loginRepository.findByUserId(dto.getUserId());
        List<Users> usersListByEmail = loginRepository.findByEmail(dto.getEmail());

        if (!usersListById.isEmpty()) {
            throw new DuplicateUserInfoCheckException("이미 사용 중인 아이디입니다.");
        }

        if (!usersListByEmail.isEmpty()) {
            throw new DuplicateUserInfoCheckException("이미 등록된 이메일입니다.");
        }

        String hashedPw = passwordEncoder.encode(dto.getPassword());

        Users users = Users.builder()
                .userId(dto.getUserId())
                .name(dto.getName())
                .email(dto.getEmail())
                .mobile(dto.getMobile())
                .password(hashedPw)
                .build();

        loginRepository.save(users);
    }

}
