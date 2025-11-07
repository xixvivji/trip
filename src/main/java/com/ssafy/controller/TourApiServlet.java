package com.ssafy.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;

import com.ssafy.model.service.TourApiService;
import com.ssafy.model.dto.Attraction;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class TourApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TourApiService tourApiService = TourApiService.getInstance();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        String path = request.getPathInfo();
        String json = "";

        if ("/all".equals(path)) {
            // 실제 구현에 맞춰 Attraction 목록 반환
            List<Attraction> data = tourApiService.searchAttractionsWithKMP(""); // 빈 keyword로 전체 조회
            json = gson.toJson(data);
        } else if ("/search/kmp".equals(path)) {
            String keyword = request.getParameter("keyword");
            List<Attraction> result = tourApiService.searchAttractionsWithKMP(keyword);
            json = gson.toJson(result);
        }
        response.getWriter().write(json);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        String path = request.getPathInfo();
        String json = "";

        if ("/route/optimal".equals(path)) {
            String startId = request.getParameter("startId");
            List<String> targetIds = parseJsonArray(request);
            Map<String, Object> route = tourApiService.findOptimalTourRoute(startId, targetIds);
            json = gson.toJson(route);
        }
        response.getWriter().write(json);
    }

    // Gson을 활용한 JSON 변환
    private String toJson(Object obj) {
        return gson.toJson(obj);
    }

    // request body에서 JSON 배열(String[]) 파싱 (예: ["1", "2", "3"])
    private List<String> parseJsonArray(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        String jsonBody = sb.toString();
        if (jsonBody == null || jsonBody.isEmpty()) return new ArrayList<>();
        return gson.fromJson(jsonBody, new TypeToken<List<String>>(){}.getType());
    }
}