package com.appartement.util;

import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
	



	    private static final String URL =
	        "jdbc:oracle:thin:@localhost:1522/XEPDB1";
	    private static final String USER = "app_user";
	    private static final String PASSWORD = "app123";

	    public static Connection getConnection() throws Exception {
	        Class.forName("oracle.jdbc.OracleDriver");
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    
	}

}
