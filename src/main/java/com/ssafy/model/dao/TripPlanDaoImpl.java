package com.ssafy.model.dao;

import com.ssafy.model.dto.TripPlan;
import com.ssafy.model.dto.TripPlanPlace;
import com.ssafy.util.DBUtil;

import java.sql.*;
import java.util.*;

public class TripPlanDaoImpl implements TripPlanDao {
    private Connection getConnection() throws SQLException {
        // DB 유틸리티 통해 커넥션 얻는 코드 예시
        return DBUtil.getConnection();
    }

    @Override
    public int insertTripPlan(TripPlan plan) {
        String sql = "INSERT INTO trip_plans (user_id, title, start_date, end_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, plan.getUserId());
            pstmt.setString(2, plan.getTitle());
            pstmt.setDate(3, new java.sql.Date(plan.getStartDate().getTime()));
            pstmt.setDate(4, new java.sql.Date(plan.getEndDate().getTime()));
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }

    @Override
    public TripPlan selectTripPlan(int id) {
        String sql = "SELECT * FROM trip_plans WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                TripPlan plan = new TripPlan();
                plan.setId(rs.getInt("id"));
                plan.setUserId(rs.getInt("user_id"));
                plan.setTitle(rs.getString("title"));
                plan.setStartDate(rs.getDate("start_date"));
                plan.setEndDate(rs.getDate("end_date"));
                plan.setCreatedAt(rs.getTimestamp("created_at"));
                // TripPlanPlaceDao 활용해서 포함된 관광지 목록도 set 가능
                return plan;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<TripPlan> selectTripPlansByUser(int userId) {
        List<TripPlan> list = new ArrayList<>();
        String sql = "SELECT * FROM trip_plans WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                TripPlan plan = new TripPlan();
                plan.setId(rs.getInt("id"));
                plan.setUserId(rs.getInt("user_id"));
                plan.setTitle(rs.getString("title"));
                plan.setStartDate(rs.getDate("start_date"));
                plan.setEndDate(rs.getDate("end_date"));
                plan.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(plan);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public int deleteTripPlan(int id) {
        String sql = "DELETE FROM trip_plans WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }
}