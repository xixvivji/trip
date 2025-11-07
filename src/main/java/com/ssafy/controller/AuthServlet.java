package com.ssafy.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;

import com.ssafy.model.dto.User;
import com.ssafy.model.service.UserService;
import com.google.gson.Gson;

public class AuthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserService();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        String path = request.getPathInfo();
        String json = "";

        if ("/login".equals(path)) {
            Map<String, String> loginData = parseJsonMap(request);
            String username = loginData.get("username");
            String password = loginData.get("password");

            Optional<User> userOpt = userService.login(username, password);

            if (userOpt.isPresent()) {
                User user = userOpt.get();
                Map<String, Object> userMap = new HashMap<>();
                userMap.put("id", user.getId());
                userMap.put("username", user.getUsername());
                userMap.put("email", user.getEmail());
                userMap.put("name", user.getName());

                Map<String, Object> resp = new HashMap<>();
                resp.put("success", true);
                resp.put("message", "로그인 성공");
                resp.put("user", userMap);

                json = gson.toJson(resp);
            } else {
                Map<String, Object> resp = new HashMap<>();
                resp.put("success", false);
                resp.put("message", "아이디 또는 비밀번호가 잘못되었습니다.");
                json = gson.toJson(resp);
            }
        } else if ("/signup".equals(path)) {
            User userData = parseJsonUser(request);
            boolean isSuccess = userService.signup(userData);

            if (isSuccess) {
                User savedUser = userService.getUserByUsername(userData.getUsername());

                Map<String, Object> userMap = new HashMap<>();
                userMap.put("id", savedUser.getId());
                userMap.put("username", savedUser.getUsername());
                userMap.put("email", savedUser.getEmail());
                userMap.put("name", savedUser.getName());

                Map<String, Object> resp = new HashMap<>();
                resp.put("success", true);
                resp.put("message", "회원가입이 완료되었습니다.");
                resp.put("user", userMap);

                json = gson.toJson(resp);
            } else {
                Map<String, Object> resp = new HashMap<>();
                resp.put("success", false);
                resp.put("message", "이미 존재하는 아이디 또는 이메일입니다.");
                json = gson.toJson(resp);
            }
        }
        response.getWriter().write(json);
    }


    private Map<String, String> parseJsonMap(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        String jsonBody = sb.toString();
     
        return gson.fromJson(jsonBody, Map.class);
    }

    private User parseJsonUser(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        String jsonBody = sb.toString();
        return gson.fromJson(jsonBody, User.class);
    }
}