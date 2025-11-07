package com.ssafy.controller;

import com.ssafy.model.dto.User;
import com.ssafy.model.service.UserService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user"); 
        String username = (user != null) ? user.getUsername() : null;
        if (username == null) {
            String msg = java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8");
            resp.sendRedirect("login?msg=" + msg);
            return;
        }
        User userInfo = userService.getUserByUsername(username);
        req.setAttribute("userInfo", userInfo);

        if ("true".equals(req.getParameter("edit"))) {
            req.getRequestDispatcher("/WEB-INF/views/editProfile.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user"); 
        String username = (user != null) ? user.getUsername() : null;
        if (username == null) {
            String msg = java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8");
            resp.sendRedirect("login?msg=" + msg);
            return;
        }
        User userInfo = userService.getUserByUsername(username);

        // -- 탈퇴 처리 추가 --
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            boolean deleted = userService.deleteUser(username);
            req.getSession().invalidate();
            String msg = deleted ? "회원 탈퇴가 완료되었습니다." : "회원 탈퇴에 실패했습니다.";
            resp.sendRedirect("login?msg=" + java.net.URLEncoder.encode(msg, "UTF-8"));
            return;
        }

        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        if (userInfo != null) {
            userService.updateUser(userInfo, name, phone, password, email);
            req.getSession().invalidate();
            String msg = java.net.URLEncoder.encode("회원정보가 수정되었습니다. 다시 로그인해주세요.", "UTF-8");
            resp.sendRedirect("login?msg=" + msg);
            return;
        } else {
            req.setAttribute("msg", "회원 정보를 찾을 수 없습니다.");
            req.setAttribute("userInfo", userInfo);
            req.getRequestDispatcher("/WEB-INF/views/editProfile.jsp").forward(req, resp);
        }
    }
}