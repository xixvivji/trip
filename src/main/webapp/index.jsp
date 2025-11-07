<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.ssafy.model.dto.User" %>
<%
    // 세션에서 User 객체를 가져오도록 수정
    User userObj = (User)session.getAttribute("user");
    String username = userObj != null ? userObj.getUsername() : null;
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>EnjoyTrip - 메인페이지</title>
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="assets/css/main.css"/>
</head>
<body>
<header class="container py-3">
    <div class="d-flex justify-content-between align-items-center">
        <div class="d-flex align-items-center">
            <div class="logo me-3">
                <span class="logo-enjoy">enjoy</span>
                <div class="logo-trip">TRIP</div>
            </div>
        </div>
        <nav class="d-flex gap-3">
            <a href="index.jsp" class="active">홈</a>
            <a href="search">지역별여행지</a>
            <a href="hotplace">핫플자랑하기</a>
            <a href="board">여행정보공유</a>
            <% if (username == null) { %>
                <a href="signup">회원가입</a>
                <a href="login">로그인</a>
            <% } else { %>
                <span class="fw-bold text-success"><%=username%>님</span>
                <a href="profile">프로필</a>
          <a href="tripplan?action=list" class="nav-link text-success">여행계획 바로가기</a>
                <form method="post" action="logout" style="display:inline;">
                    <button type="submit" name="logout" value="true" class="btn btn-link text-danger p-0">로그아웃</button>
                </form>
            <% } %>
        </nav>
    </div>
</header>
<main class="container py-5 text-center">
    <h1 class="mb-4">
        <span class="text-primary">EnjoyTrip</span>에 오신 것을 환영합니다!
    </h1>
    <p class="lead mb-5">
        우리 지역의 아름다운 여행지, 맛집, 핫플, 여행 팁을 모두 공유하세요.<br>
        회원가입하고 나만의 여행 계획도 세워보세요!
    </p>
    <div class="row mb-5">
        <!-- ... 카드 3개 ... -->
    </div>
    <div class="mb-3">
        <% if (username == null) { %>
            <a href="login" class="btn btn-primary btn-lg">로그인</a>
            <a href="signup" class="btn btn-secondary btn-lg ms-2">회원가입</a>
        <% } else { %>
            <span class="fw-bold text-success"><%=username%>님, 환영합니다!</span>
 
            <a href="profile" class="btn btn-outline-dark ms-3">내 정보 보기</a>
        <% } %>
    </div>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>