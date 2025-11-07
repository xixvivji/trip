package com.ssafy.model.dao;

import com.ssafy.model.dto.Sido;
import com.ssafy.util.DBUtil;
import java.sql.*;
import java.util.*;

public class SidoDao {
    public List<Sido> findAll() {
        List<Sido> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT no, sido_code, sido_name FROM sidos";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Sido sido = new Sido();
                sido.setNo(rs.getInt("no"));
                sido.setSidoCode(rs.getInt("sido_code"));
                sido.setSidoName(rs.getString("sido_name"));
                list.add(sido);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}