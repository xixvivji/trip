package com.ssafy.model.dto;

import java.util.Date;
import java.util.List;

public class TripPlan {
    private int id;
    private int userId;
    private String title;
    private Date startDate;
    private Date endDate;
    private Date createdAt;
    private List<TripPlanPlace> places; // 여행에 포함된 관광지 리스트

    public TripPlan() {}

    public TripPlan(int id, int userId, String title, Date startDate, Date endDate, Date createdAt, List<TripPlanPlace> places) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.createdAt = createdAt;
        this.places = places;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public List<TripPlanPlace> getPlaces() { return places; }
    public void setPlaces(List<TripPlanPlace> places) { this.places = places; }
}