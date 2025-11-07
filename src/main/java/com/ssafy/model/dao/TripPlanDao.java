package com.ssafy.model.dao;

import com.ssafy.model.dto.TripPlan;
import java.util.List;

public interface TripPlanDao {
    int insertTripPlan(TripPlan plan);                 // 여행계획 생성
    TripPlan selectTripPlan(int id);                   // 여행계획 단건 조회
    List<TripPlan> selectTripPlansByUser(int userId);  // 회원별 여행계획 목록
    int deleteTripPlan(int id);                        // 여행계획 삭제
}