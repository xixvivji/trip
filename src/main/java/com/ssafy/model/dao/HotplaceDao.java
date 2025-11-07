package com.ssafy.model.dao;

import com.ssafy.model.dto.Hotplace;
import com.ssafy.util.DBUtil;
import java.sql.*;
import java.util.*;

public class HotplaceDao {

    // 전체 핫플레이스 조회
    public List<Hotplace> findAll() {
        List<Hotplace> hotplaces = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT id, user_id, name, date, type, description, regdate FROM hotplaces;";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Hotplace hp = new Hotplace();
                hp.setId(rs.getInt("id"));
                hp.setUserId(rs.getInt("user_id"));
                hp.setName(rs.getString("name"));
                hp.setDate(rs.getDate("date").toString()); // date 타입은 toString으로 변환
                hp.setType(rs.getString("type"));
                hp.setDescription(rs.getString("description")); 
                hp.setRegdate(rs.getString("regdate"));
                hotplaces.add(hp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return hotplaces;
    }

    public void save(Hotplace hotplace) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO hotplaces (user_id, name, date, type, description, regdate) VALUES (?, ?, ?, ?, ?, ?);";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, (int)hotplace.getUserId()); 
            pstmt.setString(2, hotplace.getName());
            pstmt.setDate(3, java.sql.Date.valueOf(hotplace.getDate()));
            pstmt.setString(4, hotplace.getType());
            pstmt.setString(5, hotplace.getDescription());
            pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(pstmt, conn);
        }
    }
}