package com.ssafy.controller;

import com.ssafy.model.service.BoardService;
import com.ssafy.model.dto.BoardPost;
import com.ssafy.model.dto.User; // 로그인 정보
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.google.gson.Gson;

public class BoardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BoardService service = new BoardService();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String viewIdxStr = req.getParameter("viewIdx");
        String showEdit = req.getParameter("showEdit");
        String showDelete = req.getParameter("showDelete");
        BoardPost viewPost = null;
        int viewIdx = -1;

        if (viewIdxStr != null && !viewIdxStr.isEmpty()) {
            try {
                viewIdx = Integer.parseInt(viewIdxStr);
                viewPost = service.getPost(viewIdx);
            } catch (NumberFormatException e) {
                // 예외시 viewPost는 null, viewIdx는 -1
            }
        }

        String jsonMode = req.getParameter("json");
        if ("1".equals(jsonMode)) {
            List<BoardPost> posts = service.getAllPosts();
            String json = gson.toJson(posts);
            resp.setContentType("application/json; charset=UTF-8");
            resp.getWriter().write(json);
            return;
        }

        req.setAttribute("posts", service.getAllPosts());
        req.setAttribute("viewPost", viewPost);
        req.setAttribute("viewIdx", viewIdx);
        req.setAttribute("showEdit", showEdit);
        req.setAttribute("showDelete", showDelete);

        req.getRequestDispatcher("/WEB-INF/views/board.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mode = req.getParameter("mode");
        String errorMsg = "";
        User user = (User) req.getSession().getAttribute("user");
        Long longVal = user.getId(); 
        int userId = longVal.intValue();
        
        if (mode == null) {
            // 글 등록
            String title = req.getParameter("title");
            String content = req.getParameter("content");
            String password = req.getParameter("password");
            if (title != null && content != null && password != null &&
                !title.isEmpty() && !content.isEmpty() && !password.isEmpty()) {
                service.addPost(userId, title, content, password);
                resp.sendRedirect("board");
                return;
            }
        } else if ("edit".equals(mode)) {
            int editIdx = Integer.parseInt(req.getParameter("editIdx"));
            String editTitle = req.getParameter("editTitle");
            String editContent = req.getParameter("editContent");
            String editPassword = req.getParameter("editPassword");
            boolean success = service.updatePost(editIdx, editTitle, editContent, editPassword);
            if (success) {
                resp.sendRedirect("board?viewIdx=" + editIdx);
                return;
            } else {
                errorMsg = "수정 비밀번호가 틀렸습니다.";
                req.setAttribute("showEdit", String.valueOf(editIdx));
                req.setAttribute("viewIdx", String.valueOf(editIdx));
            }
        } else if ("delete".equals(mode)) {
            int delIdx = Integer.parseInt(req.getParameter("delIdx"));
            String delPassword = req.getParameter("delPassword");
            boolean success = service.deletePost(delIdx, delPassword);
            if (success) {
                resp.sendRedirect("board");
                return;
            } else {
                errorMsg = "삭제 비밀번호가 틀렸습니다.";
                req.setAttribute("showDelete", String.valueOf(delIdx));
                req.setAttribute("viewIdx", String.valueOf(delIdx));
            }
        }
        req.setAttribute("errorMsg", errorMsg);
        doGet(req, resp);
    }
}