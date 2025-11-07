package com.ssafy.model.service;

import com.ssafy.model.dto.TripPlan;
import com.ssafy.model.dto.TripPlanPlace;
import java.util.List;

public interface TripPlanService {
    int createTripPlan(TripPlan plan, List<TripPlanPlace> places);
    TripPlan getTripPlan(int id);
    List<TripPlan> getTripPlansByUser(int userId);
    int deleteTripPlan(int id);
}