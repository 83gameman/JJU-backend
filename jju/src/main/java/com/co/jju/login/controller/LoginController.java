package com.co.jju.login.controller;

import com.co.jju.common.CookieUtil;
import com.co.jju.login.dto.KeywordDto;
import com.co.jju.login.dto.LoginRequestDto;
import com.co.jju.login.dto.SignupRequestDto;
import com.co.jju.login.repository.LoginRepository;
import com.co.jju.login.service.LoginService;
import com.co.jju.users.entity.Users;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class LoginController {

    private final LoginService loginService;
    private final LoginRepository loginRepository;

    public LoginController(LoginService loginService, LoginRepository loginRepository) {
        this.loginService = loginService;
        this.loginRepository = loginRepository;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> processSignup(@RequestBody @Valid SignupRequestDto dto) {
        loginService.processSignup(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/findId")
    public List<Users> findByKeyword(@RequestBody @Valid KeywordDto dto) {
        String keyword = dto.getKeyword();
        // keyword가 이메일 형식이면
        if (isValidEmail(keyword)) {
            return loginRepository.findByEmailLike(keyword);
        } else {
            return loginRepository.findByNameLike(keyword);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> processLogin(@RequestBody @Valid LoginRequestDto dto, HttpServletRequest request, HttpServletResponse response) {

        boolean isLogin = loginService.processLogin(dto);

        if (isLogin) {
            HttpSession session = request.getSession();
            session.setAttribute("userId", dto.getUserId());
            if (dto.isRememberMe()) {
                CookieUtil.setCookie(response, "_userId_", dto.getUserId(), 60*24*365, false, false); // 1 year
            }
            return ResponseEntity.ok("로그인 성공!");
            //return ResponseEntity.ok(new LoginResponseDto(userId, nickname, role));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("로그인 실패");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false); // 기존 세션 가져오기
        if (session != null) {
            session.invalidate(); // 세션 제거
        }

        // 쿠키도 삭제하려면 같이 처리 가능
        //CookieUtil.setCookie(response, "_userId_", "", 0, false, false); // 쿠키 만료

        return ResponseEntity.ok("로그아웃 성공!");
    }

    @GetMapping("/session")
    public ResponseEntity<?> getLoginSession(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("userId") != null) {
            return ResponseEntity.ok(session.getAttribute("userId"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("세션 없음");
        }
    }

    private boolean isValidEmail(String email) {
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(regex);
    }

}