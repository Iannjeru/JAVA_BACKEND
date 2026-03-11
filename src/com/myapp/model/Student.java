package com.myapp.model;

public class Student{
    private int id;
    private String name;
    private int marks;
    private String course;

    //constructor
    public Student(int id, String name, int marks, String course){
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.course = course;
    }
    //Getters and setters
    public int getID(){ return id;}
    public String getName(){ return name;}
    public int getMarks(){ return marks;}
    public String getCourse(){ return course;}


    public String toString(){
        return id +"|"+name+"|"+marks+"|"+course;
    }
}