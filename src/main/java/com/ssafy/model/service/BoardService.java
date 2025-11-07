package com.ssafy.model.service;

import com.ssafy.model.dao.BoardPostDao;
import com.ssafy.model.dto.BoardPost;
import java.util.*;

public class BoardService {
    private BoardPostDao repo = new BoardPostDao();

    public List<BoardPost> getAllPosts() {
        return repo.findAll();
    }

    public BoardPost getPost(int id) {
        return repo.findById(id);
    }

    // userId 파라미터 추가! (로그인 사용자 ID)
    public void addPost(int userId, String title, String content, String password) {
        BoardPost post = new BoardPost();
        post.setUserId(userId); // ← 반드시 저장!
        post.setTitle(title);
        post.setContent(content);
        post.setPassword(password);
        post.setPostdate(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new java.util.Date()));
        repo.save(post); // DB에 저장
    }

    public boolean updatePost(int id, String title, String content, String password) {
        return repo.update(id, title, content, password);
    }

    public boolean deletePost(int id, String password) {
        return repo.delete(id, password);
    }
}