package com.ssafy.model.service;

import com.ssafy.model.dao.TripPlanDao;
import com.ssafy.model.dao.TripPlanDaoImpl;
import com.ssafy.model.dao.TripPlanPlaceDao;
import com.ssafy.model.dao.TripPlanPlaceDaoImpl;
import com.ssafy.model.dto.TripPlan;
import com.ssafy.model.dto.TripPlanPlace;
import java.util.List;

public class TripPlanServiceImpl implements TripPlanService {
    private TripPlanDao tripPlanDao = new TripPlanDaoImpl();
    private TripPlanPlaceDao tripPlanPlaceDao = new TripPlanPlaceDaoImpl();

    @Override
    public int createTripPlan(TripPlan plan, List<TripPlanPlace> places) {
        int planId = tripPlanDao.insertTripPlan(plan); // DAO에서 저장
        if (planId > 0 && places != null) {
            for (TripPlanPlace place : places) {
                place.setTripPlanId(planId);
                tripPlanPlaceDao.insertTripPlanPlace(place); // DAO에서 저장
            }
        }
        return planId;
    }

    @Override
    public TripPlan getTripPlan(int id) {
        TripPlan plan = tripPlanDao.selectTripPlan(id);
        if (plan != null) {
            List<TripPlanPlace> places = tripPlanPlaceDao.selectTripPlanPlaces(id);
            plan.setPlaces(places);
        }
        return plan;
    }

    @Override
    public List<TripPlan> getTripPlansByUser(int userId) {
        List<TripPlan> plans = tripPlanDao.selectTripPlansByUser(userId);
        for (TripPlan plan : plans) {
            List<TripPlanPlace> places = tripPlanPlaceDao.selectTripPlanPlaces(plan.getId());
            plan.setPlaces(places);
        }
        return plans;
    }

    @Override
    public int deleteTripPlan(int id) {
        tripPlanPlaceDao.deleteTripPlanPlacesByPlanId(id);
        return tripPlanDao.deleteTripPlan(id);
    }
}