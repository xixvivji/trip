<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ssafy.model.dto.User, java.util.*, com.ssafy.model.dto.Hotplace" %>
<%
    // User 객체로 세션 체크
    User userObj = (User)session.getAttribute("user");
    String username = userObj != null ? userObj.getUsername() : null;
    if (username == null) {
        response.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
        return;
    }
    List<Hotplace> hotplaces = (List<Hotplace>)request.getAttribute("hotplaces");
    if (hotplaces == null) hotplaces = new ArrayList<>();
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
  
    <title>핫플 자랑하기 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="../assets/css/main.css"/>
</head>
<body>
<header class="container py-3">
    <!-- ... 헤더 ... -->
</header>
<main class="container py-5">
<a href="index.jsp" class="btn btn-main">메인으로</a>
    <h2 class="mb-4">나만의 핫플 자랑하기</h2>
    <form method="post" action="hotplace"  class="mb-4">
        <div class="mb-3">
            <label for="placeName" class="form-label">핫플 이름</label>
            <input type="text" class="form-control" id="placeName" name="placeName" required />
        </div>
        <div class="mb-3">
            <label for="visitDate" class="form-label">다녀온 날짜</label>
            <input type="date" class="form-control" id="visitDate" name="visitDate" required />
        </div>
        <div class="mb-3">
            <label for="placeType" class="form-label">장소유형</label>
            <select class="form-select" id="placeType" name="placeType" required>
                <option value="">선택하세요</option>
                <option value="관광지">관광지</option>
                <option value="맛집">맛집</option>
                <option value="카페">카페</option>
                <option value="숙박">숙박</option>
                <option value="행사/공연/축제">행사/공연/축제</option>
                <option value="기타">기타</option>
            </select>
        </div>
        <div class="mb-3">
            <label for="description" class="form-label">핫플 상세설명</label>
            <textarea class="form-control" id="description" name="description" rows="4" required></textarea>
        </div>
        <button type="submit" class="btn btn-primary">등록</button>
    </form>
    <div class="mt-4">
        <h5 class="mb-3">등록된 핫플 목록</h5>
        <% if (hotplaces.size() == 0) { %>
            <div class="py-3 text-muted">등록된 핫플이 없습니다.</div>
        <% } else { %>
            <% for (int i = hotplaces.size()-1; i >= 0; i--) {
                Hotplace h = hotplaces.get(i); %>
                <div class="mb-3 border rounded p-3">
                    <strong><%=h.getName()%></strong> (<%=h.getType()%>)<br>
                    <span class="badge bg-info"><%=h.getDate()%></span>
                    <div class="text-muted"><%=h.getDescription()%></div>
                    <small class="text-secondary">등록: <%=h.getRegdate()%></small>
                </div>
            <% } %>
        <% } %>
    </div>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>