package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/LoginApi")
public class LoginControllerApi {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestParam("phone") String phone,
            @RequestParam("password") String password,
            @RequestParam("captcha") String userCaptcha,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();

        // 1. 验证验证码（严格区分大小写）
        String sessionCaptcha = (String) session.getAttribute("captcha");
        if (sessionCaptcha == null || !sessionCaptcha.equals(userCaptcha)) {
            response.put("success", false);
            response.put("message", "验证码错误，请注意大小写");
            return ResponseEntity.ok(response);
        }

        // 2. 验证用户名密码
        UsersEntity user = loginService.loginUser(phone, password);
        if (user != null) {
            session.setAttribute("user", user);
            session.setAttribute("currentUser", user.getUsername());
            session.setAttribute("userId", user.getUser_id());
            session.setAttribute("userType", user.getUserType());

            response.put("success", true);
            response.put("redirectUrl", "/my");
        } else {
            response.put("success", false);
            response.put("message", "用户名或密码错误");
        }
        session.removeAttribute("captcha");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/currentUser")
    public ResponseEntity<Map<String, Object>> getCurrentUser(HttpSession session) {
        String username = (String) session.getAttribute("currentUser");
        if (username != null) {
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("user", session.getAttribute("user"));
            userInfo.put("username", username);
            userInfo.put("id", session.getAttribute("userId"));
            userInfo.put("userType", session.getAttribute("userType"));
            return ResponseEntity.ok(userInfo);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/captcha")
    public ResponseEntity<Map<String, String>> generateCaptcha(HttpSession session) {
        String captcha = generateRandomCaptcha();
        session.setAttribute("captcha", captcha);

        Map<String, String> response = new HashMap<>();
        response.put("captcha", captcha);
        return ResponseEntity.ok(response);
    }

    private String generateRandomCaptcha() {
        // 包含大小写字母和数字（排除易混淆字符）
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789";
        StringBuilder captcha = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            captcha.append(chars.charAt(random.nextInt(chars.length())));
        }
        return captcha.toString();
    }

    @PostMapping("/getUsertype")
    public Map<String, Object> getUsertype(@RequestParam("phone") String phone) {
        Map<String, Object> response = new HashMap<>();
        int usertype = loginService.getUsertype(phone);
        response.put("usertype", usertype);
        return response;
    }

    @PostMapping("/getUserStatus")
    public Map<String, Object> getUserStatus(@RequestParam("phone") String phone) {
        Map<String, Object> response = new HashMap<>();
        String UserStatus = loginService.getUserStatus(phone);
        response.put("UserStatus", UserStatus);
        return response;
    }
}