package com.ssafy.model.dao;

import com.ssafy.model.dto.TripPlanPlace;
import com.ssafy.util.DBUtil;

import java.sql.*;
import java.util.*;

public class TripPlanPlaceDaoImpl implements TripPlanPlaceDao {
    private Connection getConnection() throws SQLException {
        return DBUtil.getConnection();
    }

    @Override
    public int insertTripPlanPlace(TripPlanPlace place) {
        String sql = "INSERT INTO trip_plan_places (trip_plan_id, place_id, order_num, memo) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, place.getTripPlanId());
            pstmt.setInt(2, place.getPlaceId());
            pstmt.setInt(3, place.getOrderNum());
            pstmt.setString(4, place.getMemo());
            return pstmt.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public List<TripPlanPlace> selectTripPlanPlaces(int tripPlanId) {
        List<TripPlanPlace> places = new ArrayList<>();
        String sql = "SELECT * FROM trip_plan_places WHERE trip_plan_id = ? ORDER BY order_num";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, tripPlanId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                TripPlanPlace place = new TripPlanPlace();
                place.setId(rs.getInt("id"));
                place.setTripPlanId(rs.getInt("trip_plan_id"));
                place.setPlaceId(rs.getInt("place_id"));
                place.setOrderNum(rs.getInt("order_num"));
                place.setMemo(rs.getString("memo"));
                places.add(place);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return places;
    }

    @Override
    public int deleteTripPlanPlacesByPlanId(int tripPlanId) {
        String sql = "DELETE FROM trip_plan_places WHERE trip_plan_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, tripPlanId);
            return pstmt.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }
}