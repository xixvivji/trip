<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List, com.ssafy.model.dto.TripPlan" %>
<%
    List<TripPlan> plans = (List<TripPlan>) request.getAttribute("plans");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>여행계획 목록</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
</head>
<body>
<div class="container py-5">
    <h2 class="mb-4">내 여행계획 목록</h2>
    <a href="tripplan" class="btn btn-primary mb-3">새 여행계획 만들기</a>
    <ul class="list-group">
    <% for (TripPlan plan : plans) { %>
        <li class="list-group-item d-flex justify-content-between align-items-center">
            <div>
                <a href="tripplan?action=view&id=<%=plan.getId()%>" class="fw-bold"><%=plan.getTitle()%></a>
                <span class="text-muted">(<%=plan.getStartDate()%> ~ <%=plan.getEndDate()%>)</span>
            </div>
            <form method="post" action="tripplan" style="display:inline;">
                <input type="hidden" name="action" value="delete" />
                <input type="hidden" name="id" value="<%=plan.getId()%>" />
                <button type="submit" class="btn btn-danger btn-sm">삭제</button>
            </form>
        </li>
    <% } %>
    </ul>
    <a href="index.jsp" class="btn btn-outline-secondary mt-4 w-100">메인으로</a>
</div>
</body>
</html>