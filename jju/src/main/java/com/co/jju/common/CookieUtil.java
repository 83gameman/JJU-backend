package com.co.jju.common;


import com.co.jju.config.Constant;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;


public class CookieUtil {

    private static final Logger logger = LoggerFactory.getLogger(CookieUtil.class);

    public static String getCookie(HttpServletRequest request, String cookieName) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return "";
        } else {
            String value = "";

            try {
                for (Cookie cookie : cookies) {
                    if (cookieName.equals(cookie.getName())) {
                        value = URLDecoder.decode(cookie.getValue(), Constant.ENCODING);
                        break;
                    }
                }
            } catch (UnsupportedEncodingException encodingException) {
                logger.warn("쿠키 가져오기 실패: {}", encodingException.getMessage());
            }

            return value;
        }
    }

    public static Cookie getCookieObject(HttpServletRequest request, String cookieName) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(cookieName)) {
                    return cookie;
                }
            }
        }

        return null;
    }

    public static String getCookieString(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null || cookies.length == 0) return "";

        StringBuilder buffer = new StringBuilder();
        for (Cookie cookie : cookies) {
            buffer.append(cookie.getName()).append("=").append(cookie.getValue()).append("; ");
        }

        // 마지막 "; " 제거
        if (buffer.length() > 2) {
            buffer.setLength(buffer.length() - 2);
        }

        return buffer.toString();
    }

    public static void setCookie(HttpServletResponse response, String name, String value) {
        setCookie(response, name, value, 1440, false, false);
    }

    public static void setCookie(HttpServletResponse response, String cookieName, String cookieValue, int iMinute, boolean httpOnly, boolean secure) {
        try {
            cookieValue = URLEncoder.encode(cookieValue, Constant.ENCODING);
        } catch (UnsupportedEncodingException encodingException) {
            logger.warn("쿠키 저장하기 실패: {}", encodingException.getMessage());
        }

        Cookie cookie = new Cookie(cookieName, cookieValue);
        cookie.setMaxAge(60 * iMinute);
        cookie.setPath("/");
        cookie.setHttpOnly(httpOnly);
        cookie.setSecure(secure);
        response.addCookie(cookie);
    }

}
