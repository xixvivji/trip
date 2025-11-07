<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="com.ssafy.model.dto.User" %>
<%
    // userInfo는 서블릿에서 request에 setAttribute("userInfo", ...)로 전달
    User userInfo = (User)request.getAttribute("userInfo");
    String msg = (String)request.getAttribute("msg");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>회원정보 수정 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="../assets/css/main.css"/>
</head>
<body>
<header class="container py-3">
    <!-- ... 헤더 ... -->
</header>
<main class="container py-5">
<a href="index.jsp" class="btn btn-main">메인으로</a>
    <h2 class="mb-4">회원정보 수정</h2>
    <% if (msg != null && !msg.isEmpty()) { %>
        <div class="alert alert-info"><%=msg%></div>
    <% } %>
    <% if (userInfo == null) { %>
        <div class="alert alert-warning">로그인이 필요합니다. <a href="login">로그인</a></div>
    <% } else { %>
        <form method="post" action="profile" class="mb-4">
            <div class="mb-3">
                <label for="username" class="form-label">아이디</label>
                <input type="text" class="form-control" id="username" name="username"
                       value="<%=userInfo.getUsername()%>" readonly />
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">이메일</label>
                <input type="email" class="form-control" id="email" name="email"
                       value="<%=userInfo.getEmail()%>" required />
            </div>
            <div class="mb-3">
                <label for="name" class="form-label">이름</label>
                <input type="text" class="form-control" id="name" name="name"
                       value="<%=userInfo.getName()%>" required />
            </div>
            <div class="mb-3">
                <label for="phone" class="form-label">핸드폰 번호</label>
                <input type="text" class="form-control" id="phone" name="phone"
                       value="<%=userInfo.getPhone()%>" required />
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">비밀번호 (수정 시에만 입력)</label>
                <input type="password" class="form-control" id="password" name="password"
                       value="" placeholder="새 비밀번호 입력(수정 시에만)" />
            </div>
            <button type="submit" class="btn btn-primary w-100">수정 완료</button>
            <a href="profile" class="btn btn-secondary w-100 mt-2">취소</a>
        </form>
        <!-- 회원 탈퇴 버튼 추가 -->
        <form method="post" action="profile" style="display:inline;">
            <input type="hidden" name="action" value="delete"/>
            <button type="submit" class="btn btn-outline-danger w-100 mt-2"
                    onclick="return confirm('정말 탈퇴하시겠습니까?')">회원 탈퇴</button>
        </form>
    <% } %>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>