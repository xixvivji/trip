<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.ssafy.model.dto.User" %>
<%
    // 내 정보 페이지에서도 세션/로그인 체크를 강하게 적용
    User userInfo = (User)request.getAttribute("userInfo");
    if (userInfo == null) {
        response.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
        return;
    }
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <a href="index.jsp" class="btn btn-main">메인으로</a>
    <title>내 정보 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="../assets/css/main.css"/>
</head>
<body>
<header class="container py-3">
    <!-- ... 헤더 ... -->
</header>
<main class="container py-5">
    <h2 class="mb-4">내 정보</h2>
    <div class="mb-4">
        <label class="form-label fw-bold text-primary">아이디</label>
        <div class="profile-value"><%=userInfo.getUsername()%></div>
    </div>
    <div class="mb-4">
        <label class="form-label fw-bold text-primary">이메일</label>
        <div class="profile-value"><%=userInfo.getEmail()%></div>
    </div>
    <div class="mb-4">
        <label class="form-label fw-bold text-primary">이름</label>
        <div class="profile-value"><%=userInfo.getName()%></div>
    </div>
    <div class="mb-4">
        <label class="form-label fw-bold text-primary">핸드폰 번호</label>
        <div class="profile-value"><%=userInfo.getPhone()%></div>
    </div>
    <form method="post" action="logout" style="display:inline;">
        <button type="submit" class="btn btn-danger">로그아웃</button>
    </form>
    <a href="profile?edit=true" class="btn btn-warning ms-2">수정하기</a>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>