package com.ssafy.model.dao;

import com.ssafy.model.dto.TripPlanPlace;
import java.util.List;

public interface TripPlanPlaceDao {
    int insertTripPlanPlace(TripPlanPlace place);              // 관광지 추가
    List<TripPlanPlace> selectTripPlanPlaces(int tripPlanId);  // 여행계획별 관광지 목록
    int deleteTripPlanPlacesByPlanId(int tripPlanId);          // 여행계획 내 관광지 전체 삭제
}