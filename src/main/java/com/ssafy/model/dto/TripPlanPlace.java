package com.ssafy.model.dto;

public class TripPlanPlace {
    private int id;
    private int tripPlanId;
    private int placeId;
    private int orderNum;
    private String memo;

    // 관광지 이름 필드 추가
    private String attractionTitle;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTripPlanId() { return tripPlanId; }
    public void setTripPlanId(int tripPlanId) { this.tripPlanId = tripPlanId; }

    public int getPlaceId() { return placeId; }
    public void setPlaceId(int placeId) { this.placeId = placeId; }

    public int getOrderNum() { return orderNum; }
    public void setOrderNum(int orderNum) { this.orderNum = orderNum; }

    public String getMemo() { return memo; }
    public void setMemo(String memo) { this.memo = memo; }

    public String getAttractionTitle() { return attractionTitle; }
    public void setAttractionTitle(String attractionTitle) { this.attractionTitle = attractionTitle; }
}