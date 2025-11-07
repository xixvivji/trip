<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
    String msg = (String)request.getAttribute("msg");
    Boolean pwChanged = (Boolean)request.getAttribute("pwChanged");
    if (pwChanged != null && pwChanged) {
        response.sendRedirect("login?msg=" + java.net.URLEncoder.encode("비밀번호가 성공적으로 변경되었습니다. 로그인해주세요.", "UTF-8"));
        return;
    }
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>비밀번호 찾기 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
    <link rel="stylesheet" href="../assets/css/main.css" />
    <style>
        body {
            background: linear-gradient(135deg, #f8fafc 0%, #dbeafe 100%);
        }
        .card {
            box-shadow: 0 4px 24px rgba(0,0,0,0.08);
        }
        .btn-main {
            background: #2563eb;
            color: #fff;
            border: none;
        }
        .btn-main:hover {
            background: #1d4ed8;
            color: #fff;
        }
    </style>
</head>
<body>
<header class="container py-3">
    <div class="d-flex justify-content-between align-items-center">
        <a href="index.jsp" class="btn btn-main">메인으로</a>
        <h1 class="h4 text-primary mb-0">Enjoy Trip</h1>
        <div></div>
    </div>
    <hr>
</header>
<main class="container py-5 d-flex justify-content-center align-items-center min-vh-100">
    <div class="card p-4" style="max-width: 420px; width: 100%;">
        <h2 class="mb-4 text-center text-primary">비밀번호 찾기</h2>
        <% if (msg != null && !msg.isEmpty()) { %>
            <div class="alert alert-info text-center"><%=msg%></div>
        <% } %>
        <form method="post" action="findpw" class="mb-4">
            <div class="mb-3">
                <label for="username" class="form-label">아이디</label>
                <input type="text" class="form-control" id="username" name="username" required />
            </div>
            <div class="mb-3">
                <label for="name" class="form-label">이름</label>
                <input type="text" class="form-control" id="name" name="name" required />
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">이메일</label>
                <input type="email" class="form-control" id="email" name="email" required />
            </div>
            <div class="mb-3">
                <label for="newPassword" class="form-label">새 비밀번호</label>
                <input type="password" class="form-control" id="newPassword" name="newPassword" required />
            </div>
            <button type="submit" class="btn btn-main w-100">비밀번호 변경</button>
        </form>
        <div class="d-flex justify-content-between">
            <a href="login" class="btn btn-outline-primary w-50 me-2">로그인으로</a>
            <a href="index.jsp" class="btn btn-outline-secondary w-50">메인으로</a>
        </div>
    </div>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>