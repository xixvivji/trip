package com.ssafy.model.dto;

public class BoardPost {
    private int id;
    private int userId;         
    private String title;
    private String content;
    private String password;
    private String postdate;       

    public BoardPost() {}

    public BoardPost(int id, int userId, String title, String content, String password, String postdate) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.password = password;
        this.postdate = postdate;
    }

    // Getter/Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPostdate() { return postdate; }
    public void setPostdate(String postdate) { this.postdate = postdate; }
}