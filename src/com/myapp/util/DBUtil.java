package com.myapp.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String URL = "jdbc:mysql://";
    private static final String USER = "";
    private static final String  PASSWORD = "";

    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
           // System.out.println("Connected to the Database Successfully");
           

        }catch(Exception e){
            throw new RuntimeException("Database Connection failed",e);
        }
    }

    
}
