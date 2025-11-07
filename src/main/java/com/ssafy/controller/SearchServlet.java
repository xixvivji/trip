package com.ssafy.controller;

import com.ssafy.model.dao.AttractionDao;
import com.ssafy.model.dto.Attraction;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class SearchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
        String region = req.getParameter("region");
        String type = req.getParameter("type");
        List<Attraction> attractions;
        if ((region == null || region.isEmpty()) && (type == null || type.isEmpty())) {
            attractions = new AttractionDao().findAll();
        } else {
            attractions = new AttractionDao().findByRegionAndType(region, type);
        }
        req.setAttribute("attractions", attractions);
        req.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(req, resp);
    }
}