package com.ssafy.model.dto;

public class Hotplace {
    private int id;
    private long userId;
    private String name;
    private String date; // "YYYY-MM-DD"형식
    private String type;
    private String description;
    private String regdate;

    public Hotplace() {}

    public Hotplace(int id, long userId, String name, String date, String type, String description, String regdate) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.date = date;
        this.type = type;
        this.description = description;
        this.regdate = regdate;
    }

    // Getter/Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public long getUserId() { return userId; }
    public void setUserId(long userId2) { this.userId = userId2; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getRegdate() { return regdate; }
    public void setRegdate(String regdate) { this.regdate = regdate; }
}