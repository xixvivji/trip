package com.ssafy.controller;

import com.ssafy.model.service.UserService;
import com.ssafy.model.dto.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String msg = req.getParameter("msg");
        req.setAttribute("msg", msg);
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        var userOpt = userService.login(username, password);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // 세션에 User 전체 객체 저장
            req.getSession().setAttribute("user", user);
            // 세션에 userId도 별도로 저장!
            req.getSession().setAttribute("userId", user.getId());
            resp.sendRedirect("index.jsp");
        } else {
            // 반드시 한글 메시지는 URL 인코딩!
            String errorMsg = "로그인 정보가 올바르지 않습니다.";
            resp.sendRedirect("login?msg=" + java.net.URLEncoder.encode(errorMsg, "UTF-8"));
        }
    }
}