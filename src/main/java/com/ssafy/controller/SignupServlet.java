package com.ssafy.controller;

import com.ssafy.model.dto.User;
import com.ssafy.model.service.UserService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String msg = req.getParameter("msg");
        req.setAttribute("msg", msg);
        req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        String msg = "";
        if (username == null || email == null || name == null || phone == null ||
            password == null || confirmPassword == null ||
            username.isEmpty() || email.isEmpty() || name.isEmpty() || phone.isEmpty() ||
            password.isEmpty() || confirmPassword.isEmpty()) {
            msg = "모든 필드를 입력해주세요.";
        } else if (!password.equals(confirmPassword)) {
            msg = "비밀번호가 일치하지 않습니다.";
        } else if (!userService.signup(new User(null, username, email, password, name, phone))) {
            msg = "이미 존재하는 아이디 또는 이메일입니다.";
        } else {
            User savedUser = userService.getUserByUsername(username);
            req.getSession().setAttribute("user", savedUser); // username 대신 User 객체 저장
            msg = username + "님, 회원가입이 완료되었습니다!";
            String encodedMsg = java.net.URLEncoder.encode(msg, "UTF-8");
            resp.sendRedirect("index.jsp?msg=" + encodedMsg);
            return;
        }
        req.setAttribute("msg", msg);
        req.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(req, resp);
    }
}