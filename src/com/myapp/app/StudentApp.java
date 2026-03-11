package com.myapp.app;

import com.myapp.dao.StudentDAO;
import com.myapp.model.Student;

import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        int choice = 0;

        do{
            System.out.println("===========<>STUDENT MANAGEMENT SYSTEM<>==================");
            System.out.println("\n1. Add Student Data");
            System.out.println("\n2. View Student Deatails");
            System.out.println("\n3. Update Student");
            System.out.println("\n4. Delete Student");
            System.out.println("\n5. Exit Program");

            try{

                System.out.print("Select Your Preffered Choice: ");
                choice = input.nextInt();

            }catch(Exception e){
                System.out.println("Invalid choice,PLease try Again!");
            }
            // 1.The Method That Adds student to the Database
            if(choice==1){
                System.out.print("ID: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Name: ");
                String name = input.nextLine();

                System.out.print("Marks: ");
                int marks = input.nextInt();
                input.nextLine();
                if(marks<0 | marks>500){
                    System.out.println("Invalid Marks! marks must be 0 - 500");
                    break;
                }

                System.out.print("Course: ");
                String course = input.nextLine();
                
                dao.addStudent(new Student(id, name,marks, course));


            }
            // 2.The method that reads from the database
            if(choice==2){
                dao.viewStudent();
                System.out.println("viewStudents() called");


            }
            //3.The method that updates the Database 
            if(choice==3){
                System.out.print("Enter Student Id to update: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Enter new Marks: ");
                int marks = input.nextInt();
                input.nextLine();

                System.out.print("Enter new Course: ");
                String course = input.nextLine();

                dao.updateStudent(id, course, marks, course);
                return;


            }
            //4.The method that Deletes from database
            if(choice==4){
                System.out.print("Enter Student Id to Delete: ");
                int id =input.nextInt();
                input.nextLine();

                dao.deleteStudent(id);
            }
            //5.Exiting the Program
            if(choice==5){
                System.out.println("========Terminating the Program==========\n");
                System.out.println("=========<>GoodBye!!<>====================");
                break;
            }

        }while(choice!=3);
        input.close();
    }
    
}
