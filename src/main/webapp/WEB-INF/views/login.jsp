<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
    String msg = (String)request.getAttribute("msg");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>로그인 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
    <link rel="stylesheet" href="../assets/css/main.css" />
</head>
<body>
<header class="container py-3">
    <!-- ... 헤더 ... -->
</header>
<main class="container py-5">
    <h2 class="mb-4">로그인</h2>
    <% if (msg != null && !msg.isEmpty()) { %>
        <div class="alert alert-info"><%=msg%></div>
    <% } %>
    <form method="post" action="login" class="mb-4">
        <div class="mb-3">
            <label for="username" class="form-label">아이디</label>
            <input type="text" class="form-control" id="username" name="username" required />
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">비밀번호</label>
            <input type="password" class="form-control" id="password" name="password" required />
        </div>
        <button type="submit" class="btn btn-primary w-100">로그인</button>
    </form>
    <div class="mt-3 text-center">
        계정이 없으신가요? <a href="signup">회원가입</a>
        <br>
        <a href="findpw" class="btn btn-link">비밀번호 찾기</a>
    </div>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>