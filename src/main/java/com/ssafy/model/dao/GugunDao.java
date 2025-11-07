package com.ssafy.model.dao;

import com.ssafy.model.dto.Gugun;
import com.ssafy.util.DBUtil;
import java.sql.*;
import java.util.*;

public class GugunDao {
    public List<Gugun> findAll() {
        List<Gugun> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT no, sido_code, gugun_code, gugun_name FROM guguns";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Gugun gugun = new Gugun();
                gugun.setNo(rs.getInt("no"));
                gugun.setSidoCode(rs.getInt("sido_code"));
                gugun.setGugunCode(rs.getInt("gugun_code"));
                gugun.setGugunName(rs.getString("gugun_name"));
                list.add(gugun);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }

    // 시도코드별 구군 목록 조회
    public List<Gugun> findBySidoCode(int sidoCode) {
        List<Gugun> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT no, sido_code, gugun_code, gugun_name FROM guguns WHERE sido_code = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, sidoCode);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Gugun gugun = new Gugun();
                gugun.setNo(rs.getInt("no"));
                gugun.setSidoCode(rs.getInt("sido_code"));
                gugun.setGugunCode(rs.getInt("gugun_code"));
                gugun.setGugunName(rs.getString("gugun_name"));
                list.add(gugun);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}