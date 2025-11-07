package com.ssafy.controller;

import com.ssafy.model.service.UserService;
import com.ssafy.model.dto.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class FindPwServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/findpw.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String newPassword = req.getParameter("newPassword");

        User user = userService.getUserByUsername(username);
        if (user != null && user.getName().equals(name) && user.getEmail().equals(email)) {
            userService.updatePassword(user.getId(), newPassword);
            req.setAttribute("pwChanged", true); // 비밀번호 변경 성공 시
        } else {
            req.setAttribute("msg", "입력 정보가 일치하는 회원이 없습니다."); // 실패 메시지
        }
        req.getRequestDispatcher("/WEB-INF/views/findpw.jsp").forward(req, resp);
    }
}