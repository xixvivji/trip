package com.ssafy.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/ssafy_trip";    
    private static final String USER = "ssafy";
    private static final String PASSWORD = "ssafy";

    // 드라이버 로딩: static block에서 한 번만 실행됨
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
     
    // 커넥션 얻기: profileSQL 옵션은 성능 프로파일링용(없어도 무방)
    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();
        properties.setProperty("user", USER);
        properties.setProperty("password", PASSWORD);
        properties.setProperty("profileSQL", "true");
        return DriverManager.getConnection(URL, properties);
    }
    
    // 자원 해제: null 체크 후 close() 호출
    public static void close(AutoCloseable... closeables) {
        for (AutoCloseable res : closeables) {
            if (res != null) {
                try {
                    res.close();
                } catch (Exception e) {
                    // log or ignore
                }
            }
        }
    }
}