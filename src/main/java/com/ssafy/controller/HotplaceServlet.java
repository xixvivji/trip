package com.ssafy.controller;

import com.ssafy.model.service.HotplaceService;
import com.ssafy.model.dto.Hotplace;
import com.ssafy.model.dto.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class HotplaceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private HotplaceService service = new HotplaceService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
            return;
        }
        List<Hotplace> hotplaces = service.getAllHotplaces();
        req.setAttribute("hotplaces", hotplaces);
        req.getRequestDispatcher("/WEB-INF/views/hotplace.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        System.out.println("HotplaceServlet.doPost 진입"); // 로그추가!
        User user = (User) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
            return;
        }
        long userId = user.getId();
        String name = req.getParameter("placeName");
        String date = req.getParameter("visitDate");
        String type = req.getParameter("placeType");
        String description = req.getParameter("description");
        System.out.println("파라미터: userId=" + userId + ", name=" + name + ", date=" + date + ", type=" + type + ", description=" + description); // 로그추가!
        boolean ok = service.addHotplace(userId, name, date, type, description);
        System.out.println("핫플 등록 결과(ok)=" + ok); // 로그추가!
        resp.sendRedirect("hotplace");
    }
}