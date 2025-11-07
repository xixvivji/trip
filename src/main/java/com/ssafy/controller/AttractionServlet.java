package com.ssafy.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

import com.ssafy.model.service.TourApiService;
import com.ssafy.model.dto.Attraction;
import com.google.gson.Gson;

public class AttractionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TourApiService tourApiService = TourApiService.getInstance();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        String path = request.getPathInfo();
        String json = "";

        if ("/attractions".equals(path)) {
            // DB에서 전체 관광지 목록 조회
            List<Attraction> allAttractions = tourApiService.searchAttractionsWithKMP(""); // 빈 문자열로 전체 조회
            json = gson.toJson(allAttractions);
        } else if ("/search".equals(path)) {
            // 키워드 기반 관광지 검색 (예: /search?keyword=서울)
            String keyword = request.getParameter("keyword");
            List<Attraction> result = tourApiService.searchAttractionsWithKMP(keyword);
            json = gson.toJson(result);
        } else if ("/test".equals(path)) {
            Map<String, String> responseMap = new HashMap<>();
            responseMap.put("status", "success");
            responseMap.put("message", "Backend is running!");
            responseMap.put("timestamp", new Date().toString());
            json = gson.toJson(responseMap);
        } else {
            Map<String, String> errorMap = new HashMap<>();
            errorMap.put("error", "Invalid path");
            json = gson.toJson(errorMap);
        }
        response.getWriter().write(json);
    }
}