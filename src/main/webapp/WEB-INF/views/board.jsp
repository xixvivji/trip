<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.ssafy.model.dto.BoardPost, com.ssafy.model.dto.User, java.util.*" %>
<%
    // 세션에서 User 객체를 가져오도록 수정
    User userObj = (User)session.getAttribute("user");
    String username = userObj != null ? userObj.getUsername() : null;
    if (username == null) {
        response.sendRedirect("login?msg=" + java.net.URLEncoder.encode("로그인 후 이용 가능합니다.", "UTF-8"));
        return;
    }

    List<BoardPost> posts = (List<BoardPost>)request.getAttribute("posts");
    String errorMsg = (String)request.getAttribute("errorMsg");
    BoardPost viewPost = (BoardPost)request.getAttribute("viewPost");
    int viewIdx = request.getAttribute("viewIdx") != null ? (Integer)request.getAttribute("viewIdx") : -1;
    String showEdit = (String)request.getAttribute("showEdit");
    String showDelete = (String)request.getAttribute("showDelete");
    int showEditIdx = showEdit != null && !showEdit.isEmpty() ? Integer.parseInt(showEdit) : -1;
    int showDeleteIdx = showDelete != null && !showDelete.isEmpty() ? Integer.parseInt(showDelete) : -1;
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>여행정보공유 - Enjoy Trip</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"/>
    <link rel="stylesheet" href="../assets/css/main.css"/>
</head>
<body>
<header class="container py-3">
    <!-- ... 헤더 ... -->
</header>
<main class="container py-5">
<a href="index.jsp" class="btn btn-main">메인으로</a>
    <h1 class="mb-4">여행정보공유 게시판</h1>
    
    <% if (errorMsg != null && !errorMsg.isEmpty()) { %>
        <div class="alert alert-danger"><%= errorMsg %></div>
    <% } %>
    <%-- 조회 화면 --%>
    <% if (viewPost != null) { %>
        <div class="card my-4">
            <div class="card-header">
                <h4><%=viewPost.getTitle()%></h4>
            </div>
            <div class="card-body">
                <div class="mb-2 text-muted">
                    <%=viewPost.getPostdate()%>
                    <%-- 작성자 정보 --%>
                    <%-- 작성자 번호: <%=viewPost.getUserId()%> --%>
                </div>
                <div><%=viewPost.getContent()%></div>
                <div class="mt-4">
                    <% if (showEditIdx == viewIdx) { %>
                        <%-- 수정 폼 --%>
                        <form method="post" action="board?viewIdx=<%=viewIdx%>&showEdit=<%=viewIdx%>">
                            <input type="hidden" name="mode" value="edit" />
                            <input type="hidden" name="editIdx" value="<%=viewIdx%>" />
                            <div class="mb-2">
                                <input type="text" name="editTitle" value="<%=viewPost.getTitle()%>" class="form-control" required />
                            </div>
                            <div class="mb-2">
                                <textarea name="editContent" class="form-control" rows="3" required><%=viewPost.getContent()%></textarea>
                            </div>
                            <div class="mb-2">
                                <input type="password" name="editPassword" class="form-control" placeholder="비밀번호" required />
                            </div>
                            <button type="submit" class="btn btn-success btn-sm">수정완료</button>
                            <a href="board?viewIdx=<%=viewIdx%>" class="btn btn-secondary btn-sm">취소</a>
                        </form>
                    <% } else if (showDeleteIdx == viewIdx) { %>
                        <%-- 삭제 폼 --%>
                        <form method="post" action="board?viewIdx=<%=viewIdx%>&showDelete=<%=viewIdx%>">
                            <input type="hidden" name="mode" value="delete" />
                            <input type="hidden" name="delIdx" value="<%=viewIdx%>" />
                            <div class="mb-2">
                                <input type="password" name="delPassword" class="form-control" placeholder="비밀번호" required />
                            </div>
                            <button type="submit" class="btn btn-danger btn-sm">삭제완료</button>
                            <a href="board?viewIdx=<%=viewIdx%>" class="btn btn-secondary btn-sm">취소</a>
                        </form>
                    <% } else { %>
                        <form method="get" action="board" style="display:inline;">
                            <input type="hidden" name="viewIdx" value="<%=viewIdx%>" />
                            <input type="hidden" name="showEdit" value="<%=viewIdx%>" />
                            <button type="submit" class="btn btn-outline-warning btn-sm">수정</button>
                        </form>
                        <form method="get" action="board" style="display:inline;">
                            <input type="hidden" name="viewIdx" value="<%=viewIdx%>" />
                            <input type="hidden" name="showDelete" value="<%=viewIdx%>" />
                            <button type="submit" class="btn btn-outline-danger btn-sm">삭제</button>
                        </form>
                        <form method="get" action="board" style="display:inline;">
                            <button type="submit" class="btn btn-secondary btn-sm">목록으로</button>
                        </form>
                    <% } %>
                </div>
            </div>
        </div>
    <% } else { %>
        <%-- 글쓰기 폼 --%>
        <form method="post" action="board" class="mb-4">
            <div class="mb-3">
                <label for="title" class="form-label">제목</label>
                <input type="text" class="form-control" id="title" name="title" required />
            </div>
            <div class="mb-3">
                <label for="content" class="form-label">내용</label>
                <textarea class="form-control" id="content" name="content" rows="4" required></textarea>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">비밀번호</label>
                <input type="password" class="form-control" id="password" name="password" required />
            </div>
            <button type="submit" class="btn btn-primary">글쓰기</button>
        </form>
        <%-- 게시글 목록 --%>
        <div class="board-container mt-4">
            <% if (posts == null || posts.size() == 0) { %>
                <div class="py-5 text-muted text-center">게시글이 없습니다.</div>
            <% } else { %>
                <% for (int i = posts.size() - 1; i >= 0; i--) { 
                    BoardPost post = posts.get(i); %>
                    <div class="post-item mb-3">
                        <h5 class="post-title">
                            <!-- 게시글 상세 페이지는 DB의 id로 이동 -->
                            <a href="board?viewIdx=<%=post.getId()%>" style="text-decoration:none;"><%=post.getTitle()%></a>
                        </h5>
                        <div class="post-meta small text-muted mb-2">
                            <%=post.getPostdate()%>
                            <%-- 작성자 정보 --%>
                            <%-- 작성자 번호: <%=post.getUserId()%> --%>
                        </div>
                        <div class="post-content"><%=post.getContent()%></div>
                    </div>
                <% } %>
            <% } %>
        </div>
    <% } %>
</main>
<footer class="container py-4 text-muted text-center">
    &copy; 2025 EnjoyTrip
</footer>
</body>
</html>