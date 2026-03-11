package com.myapp.dao;

import com.myapp.model.Student;
import com.myapp.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO{

    public void addStudent(Student s){
        String sql = "INSERT INTO personal_Details VALUES(?, ?, ?, ?)";

        try{
            Connection conn = DBUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, s.getID());
            stmt.setString(2, s.getName());
            stmt.setInt(3, s.getMarks());
            stmt.setString(4, s.getCourse());

            stmt.executeUpdate();
            System.out.println("Student Saved Successfully!!");

        }catch(Exception e){
            System.out.println("Failed to Save Student!!");
            e.printStackTrace();
        }
    }
    public void viewStudent(){
        String sql = "SELECT * FROM  personal_Details";

        try{
            Connection conn = DBUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int marks = rs.getInt("marks");
                String course = rs.getString("course");
            }
        }catch(Exception e){
            System.out.println("Failed to fetch data!");
            e.printStackTrace();
        }
    }
    public void updateStudent(int id, String newName ,int newMarksmarks , String newCourse){
        String sql = "UPDATE personal_Details SET marks = ?, course = ? where id = ?";

        try{
            Connection conn = DBUtil.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, newMarksmarks);
            stmt.setString(2, newCourse);
            stmt.setInt(3, id);

            int rows = stmt.executeUpdate();
            if(rows>0){
                System.out.println("Student Updated Successfully!");
                //return;

            }else{
                System.out.println("No student found with ID: " +id);

            }


        }catch(Exception e){
            System.out.println("Failed to update Student!");
            e.printStackTrace();
        }
        }
        public void deleteStudent(int id){
            String sql = "DELETE FROM personal_Details WHERE id = ?";
            
            try{
                Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setInt(1, id);

                int rows = stmt.executeUpdate();
                if(rows> 0){
                    System.out.println("Student deleted Successfully!");

                }else{
                    System.out.println("No Student Found with Id: "+ id);

                }
            }catch(Exception e){
                System.out.println("Failed To delete Student!");
                e.printStackTrace();
            }
        }
    }
