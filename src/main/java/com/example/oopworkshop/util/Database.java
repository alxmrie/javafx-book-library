package com.example.oopworkshop.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:postgresql://aws-1-ap-northeast-2.pooler.supabase.com:6543/postgres";
    private static final String USER = "postgres.lrsdwwmjgibnrxtosfng";
    private static final String PASSWORD = "DataBaseVerseRomans818"; // replace with your real password

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
