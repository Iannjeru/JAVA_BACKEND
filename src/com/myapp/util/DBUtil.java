package com.myapp.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER = "root";
    private static final String  PASSWORD = "1256";

    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
           // System.out.println("Connected to the Database Successfully");
           

        }catch(Exception e){
            throw new RuntimeException("Database Connection failed",e);
        }
    }

    
}
