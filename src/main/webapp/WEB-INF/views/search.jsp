<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.ssafy.model.dto.User, com.ssafy.model.dao.AttractionDao, com.ssafy.model.dto.Attraction, java.util.*" %>
<%
    // 세션에서 User 객체로 인증 체크
    User userObj = (User)session.getAttribute("user");
    String username = userObj != null ? userObj.getUsername() : null;
    if (username == null) {
        response.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
        return;
    }

    // 검색 파라미터 받기
    String region = request.getParameter("region");
    String type = request.getParameter("type");

    // DB에서 관광지 리스트 가져오기 (필터링 기능 추가)
    List<Attraction> attractions;
    if ((region == null || region.isEmpty()) && (type == null || type.isEmpty())) {
        attractions = new AttractionDao().findAll();
    } else {
        attractions = new AttractionDao().findByRegionAndType(region, type);
    }
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>지역별 관광지 검색 - EnjoyTrip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="../assets/css/main.css"/>
</head>
<body>
<header class="container py-3">
    <a href="index.jsp" class="btn btn-main">메인으로</a>
</header>
<main class="container py-5">
    <h2 class="mb-4">지역/컨텐츠별 관광지 검색</h2>
    <!-- 1. 검색 폼 -->
    <form method="get" action="search" class="row g-3 mb-4">
        <div class="col-md-3">
            <select name="region" class="form-select">
               <option value="">지역 선택</option>
               <option value="서울특별시">서울특별시</option>
               <option value="부산광역시">부산광역시</option>
               <option value="제주특별자치도">제주특별자치도</option>
               <option value="광주광역시">광주광역시</option>
               <option value="경기도">경기도</option>
               <option value="강원특별자치도">강원특별자치도</option>
               <option value="충청남도">충청남도</option>
               <option value="충청북도">충청북도</option>
               <option value="경상북도">경상북도</option>
               <option value="경상남도">경상남도</option>
               <option value="전라북도">전라북도</option>
               <option value="전라남도">전라남도</option>
               <option value="인천광역시">인천광역시</option>
            </select>
        </div>
        <div class="col-md-3">
            <select name="type" class="form-select">
                <option value="">컨텐츠 타입 선택</option>
                <option value="관광지">관광지</option>
                <option value="숙박">숙박</option>
                <option value="음식점">음식점</option>
                <option value="문화">문화</option>
                <option value="공연">공연</option>
                <option value="코스">코스</option>
                <option value="쇼핑">쇼핑</option>
            </select>
        </div>
        <div class="col-md-3">
            <button type="submit" class="btn btn-primary w-100">검색</button>
        </div>
    </form>
    
    <!-- 2. 결과 리스트 -->
    <ul class="list-group">
    <% 
        int resultCnt = 0;
        for (Attraction attr : attractions) {
            boolean regionMatch = (region == null || region.isEmpty()) || (attr.getAddr1() != null && attr.getAddr1().contains(region));
            boolean typeMatch = true;
            if (type != null && !type.isEmpty()) {
                String title = attr.getTitle() != null ? attr.getTitle() : "";
                String addr = attr.getAddr1() != null ? attr.getAddr1() : "";
                typeMatch = title.contains(type) || addr.contains(type);
            }
            if (regionMatch && typeMatch) {
    %>
        <li class="list-group-item">
            <strong><%= attr.getTitle() %></strong>
            <% if (attr.getAddr1() != null) { %> - <%= attr.getAddr1() %> <% } %>
            <%-- 지도 없이 장소명/주소만 표시 --%>
        </li>
    <%
                resultCnt++;
            }
        }
        if (resultCnt == 0) {
    %>
        <div class="mt-3 text-muted">검색 결과가 없습니다.</div>
    <% } %>
    </ul>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>