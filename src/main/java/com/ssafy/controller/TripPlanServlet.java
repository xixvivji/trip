package com.ssafy.controller;

import com.ssafy.model.dto.TripPlan;
import com.ssafy.model.dto.TripPlanPlace;
import com.ssafy.model.dto.Attraction;
import com.ssafy.model.service.TripPlanService;
import com.ssafy.model.service.TripPlanServiceImpl;
import com.ssafy.model.service.AttractionService;
import com.ssafy.model.service.AttractionServiceImpl;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TripPlanServlet extends HttpServlet {
    private TripPlanService tripPlanService = new TripPlanServiceImpl();
    private AttractionService attractionService = new AttractionServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        Long userIdLong = (Long) req.getSession().getAttribute("userId");
        if (userIdLong == null) {
            resp.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
            return;
        }
        int userId = userIdLong.intValue();

        if ("list".equals(action)) {
            List<TripPlan> plans = tripPlanService.getTripPlansByUser(userId);
            req.setAttribute("plans", plans);
            req.getRequestDispatcher("/WEB-INF/views/tripplan_list.jsp").forward(req, resp);
        } else if ("view".equals(action)) {
            int planId = Integer.parseInt(req.getParameter("id"));
            TripPlan plan = tripPlanService.getTripPlan(planId);

            // 관광지 이름 세팅
            List<TripPlanPlace> places = plan.getPlaces();
            if (places != null && !places.isEmpty()) {
                // 전체 관광지 한번만 불러오기
                List<Attraction> allAttractions = attractionService.getAttractionsByRegionAndType("", "");
                for (TripPlanPlace place : places) {
                    for (Attraction attr : allAttractions) {
                        if (attr.getNo() == place.getPlaceId()) {
                            place.setAttractionTitle(attr.getTitle());
                            break;
                        }
                    }
                }
            }
            req.setAttribute("plan", plan);
            req.getRequestDispatcher("/WEB-INF/views/tripplan_detail.jsp").forward(req, resp);
        } else if ("searchPlace".equals(action)) {
            String keyword = req.getParameter("keyword");
            List<Attraction> attractions = attractionService.getAttractionsByRegionAndType("", keyword);
            req.setAttribute("attractions", attractions);
            req.getRequestDispatcher("/WEB-INF/views/tripplan.jsp").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/tripplan.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("create".equals(action)) {
            Long userIdLong = (Long) req.getSession().getAttribute("userId");
            if (userIdLong == null) {
                resp.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
                return;
            }
            int userId = userIdLong.intValue();
            String title = req.getParameter("title");
            String startDateStr = req.getParameter("startDate");
            String endDateStr = req.getParameter("endDate");

            TripPlan plan = new TripPlan();
            plan.setUserId(userId);
            plan.setTitle(title);
            plan.setStartDate(java.sql.Date.valueOf(startDateStr));
            plan.setEndDate(java.sql.Date.valueOf(endDateStr));

            String[] placeIds = req.getParameterValues("placeId[]");
            String[] orderNums = req.getParameterValues("orderNum[]");
            String[] memos = req.getParameterValues("memo[]");

            List<TripPlanPlace> places = new ArrayList<>();
            if (placeIds != null) {
                for (int i = 0; i < placeIds.length; i++) {
                    if (placeIds[i] == null || placeIds[i].isEmpty() || orderNums[i] == null || orderNums[i].isEmpty())
                        continue; // 빈 값 행은 건너뜀
                    try {
                        int placeId = Integer.parseInt(placeIds[i]);
                        int orderNum = Integer.parseInt(orderNums[i]);
                        TripPlanPlace place = new TripPlanPlace();
                        place.setPlaceId(placeId);
                        place.setOrderNum(orderNum);
                        place.setMemo(memos != null ? memos[i] : "");
                        places.add(place);
                    } catch (NumberFormatException e) {
                        req.setAttribute("msg", "관광지와 순서는 반드시 선택해주세요.");
                        req.getRequestDispatcher("/WEB-INF/views/tripplan.jsp").forward(req, resp);
                        return;
                    }
                }
            }
            if (places.isEmpty()) {
                req.setAttribute("msg", "여행지와 순서를 반드시 한 개 이상 입력해주세요.");
                req.getRequestDispatcher("/WEB-INF/views/tripplan.jsp").forward(req, resp);
                return;
            }
            int planId = tripPlanService.createTripPlan(plan, places);
            resp.sendRedirect("tripplan?action=view&id=" + planId);
        } else if ("delete".equals(action)) {
            int planId = Integer.parseInt(req.getParameter("id"));
            tripPlanService.deleteTripPlan(planId);
            resp.sendRedirect("tripplan?action=list");
        }
    }
}