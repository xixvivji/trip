package com.ssafy.model.dao;

import com.ssafy.model.dto.ContentType;
import com.ssafy.util.DBUtil;
import java.sql.*;
import java.util.*;

public class ContentTypeDao {
    public List<ContentType> findAll() {
        List<ContentType> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "SELECT content_type_id, content_type_name FROM contenttypes";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                ContentType ct = new ContentType();
                ct.setContentTypeId(rs.getInt("content_type_id"));
                ct.setContentTypeName(rs.getString("content_type_name"));
                list.add(ct);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, pstmt, conn);
        }
        return list;
    }
}