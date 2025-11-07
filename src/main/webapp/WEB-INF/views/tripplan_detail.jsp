<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.ssafy.model.dto.TripPlan, com.ssafy.model.dto.TripPlanPlace, java.util.List" %>
<%
    TripPlan plan = (TripPlan) request.getAttribute("plan");
    List<TripPlanPlace> places = plan.getPlaces();
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>여행계획 상세</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
</head>
<body>
<div class="container py-5">
    <h2 class="mb-4"><%=plan.getTitle()%></h2>
    <p>기간: <%=plan.getStartDate()%> ~ <%=plan.getEndDate()%></p>
    <h5>경로</h5>
    <ol class="list-group mb-4">
    <% for (TripPlanPlace place : places) { %>
        <li class="list-group-item">
            관광지: <%=place.getAttractionTitle()%>
            | 순서: <%=place.getOrderNum()%>
            <% if (place.getMemo() != null && !place.getMemo().isEmpty()) { %>
                | 메모: <%=place.getMemo()%>
            <% } %>
        </li>
    <% } %>
    </ol>
    <div id="map" style="width:100%;height:400px;" class="mb-4"></div>
    <a href="tripplan?action=list" class="btn btn-secondary w-100">목록으로</a>
    <a href="index.jsp" class="btn btn-outline-secondary w-100 mt-2">메인으로</a>
</div>
</body>
</html>