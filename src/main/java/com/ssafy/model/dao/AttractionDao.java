package com.ssafy.model.dao;

import com.ssafy.model.dto.Attraction;
import com.ssafy.util.DBUtil;
import java.sql.*;
import java.util.*;

public class AttractionDao {
	
    public List<Attraction> findAll() {
        List<Attraction> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT no, content_id, title, content_type_id, area_code, si_gun_gu_code, first_image1, first_image2, map_level, latitude, longitude, tel, addr1, addr2, homepage, overview FROM attractions";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Attraction attr = new Attraction();
                attr.setNo(rs.getInt("no"));
                attr.setContentId(rs.getInt("content_id"));
                attr.setTitle(rs.getString("title"));
                attr.setContentTypeId(rs.getInt("content_type_id"));
                attr.setAreaCode(rs.getInt("area_code"));
                attr.setSiGunGuCode(rs.getInt("si_gun_gu_code"));
                attr.setFirstImage1(rs.getString("first_image1"));
                attr.setFirstImage2(rs.getString("first_image2"));
                attr.setMapLevel(rs.getInt("map_level"));
                attr.setLatitude(rs.getDouble("latitude"));
                attr.setLongitude(rs.getDouble("longitude"));
                attr.setTel(rs.getString("tel"));
                attr.setAddr1(rs.getString("addr1"));
                attr.setAddr2(rs.getString("addr2"));
                attr.setHomepage(rs.getString("homepage"));
                attr.setOverview(rs.getString("overview"));
                list.add(attr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
    
    
    
    
    public List<Attraction> findByRegionAndType(String region, String type) {
        List<Attraction> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            StringBuilder sql = new StringBuilder("SELECT * FROM attractions WHERE 1=1");
            List<Object> params = new ArrayList<>();
            if (region != null && !region.isEmpty()) {
                sql.append(" AND addr1 LIKE ?");
                params.add("%" + region + "%");
            }
            if (type != null && !type.isEmpty()) {
                sql.append(" AND (title LIKE ? OR addr1 LIKE ?)");
                params.add("%" + type + "%");
                params.add("%" + type + "%");
            }
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i+1, params.get(i));
            }
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Attraction attr = new Attraction();
                attr.setNo(rs.getInt("no"));
                attr.setContentId(rs.getInt("content_id"));
                attr.setTitle(rs.getString("title"));
                attr.setContentTypeId(rs.getInt("content_type_id"));
                attr.setAreaCode(rs.getInt("area_code"));
                attr.setSiGunGuCode(rs.getInt("si_gun_gu_code"));
                attr.setFirstImage1(rs.getString("first_image1"));
                attr.setFirstImage2(rs.getString("first_image2"));
                attr.setMapLevel(rs.getInt("map_level"));
                attr.setLatitude(rs.getDouble("latitude"));
                attr.setLongitude(rs.getDouble("longitude"));
                attr.setTel(rs.getString("tel"));
                attr.setAddr1(rs.getString("addr1"));
                attr.setAddr2(rs.getString("addr2"));
                attr.setHomepage(rs.getString("homepage"));
                attr.setOverview(rs.getString("overview"));
                list.add(attr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}