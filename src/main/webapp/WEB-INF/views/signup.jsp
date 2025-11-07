<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
    String msg = (String)request.getAttribute("msg");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>회원가입 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
    <link rel="stylesheet" href="../assets/css/main.css" />
</head>
<body>
<header class="container py-3">
    <!-- ...헤더... -->
</header>
<main class="container py-5">
    <h2 class="mb-4">회원가입</h2>
    <% if (msg != null && !msg.isEmpty()) { %>
        <div class="alert alert-info"><%=msg%></div>
    <% } %>
    <form method="post" action="signup" class="mb-4">
        <div class="mb-3">
            <label for="username" class="form-label">아이디 *</label>
            <input type="text" class="form-control" id="username" name="username" required />
        </div>
        <div class="mb-3">
            <label for="email" class="form-label">이메일 *</label>
            <input type="email" class="form-control" id="email" name="email" required />
        </div>
        <div class="mb-3">
            <label for="name" class="form-label">이름 *</label>
            <input type="text" class="form-control" id="name" name="name" required />
        </div>
        <div class="mb-3">
            <label for="phone" class="form-label">핸드폰 번호 *</label>
            <input type="text" class="form-control" id="phone" name="phone" required />
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">비밀번호 *</label>
            <input type="password" class="form-control" id="password" name="password" required />
        </div>
        <div class="mb-3">
            <label for="confirmPassword" class="form-label">비밀번호 확인 *</label>
            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required />
        </div>
        <button type="submit" class="btn btn-primary w-100">회원가입 완료</button>
    </form>
    <div class="mt-3 text-center">
        이미 계정이 있으신가요? <a href="login">로그인하기</a>
    </div>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>