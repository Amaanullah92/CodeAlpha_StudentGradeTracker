
package com.mycompany.studentsgradetracker;

import java.util.ArrayList;


public class Student {
    private String name;
    private int rollNum;
    private ArrayList<Double> grades;
    
    Student(String name,int rollNum){
    this.name = name;
    this.rollNum = rollNum;
    this.grades = new ArrayList<>();
    }
    
    public String getName(){
    return name;
    }
    
    public int getRollNumber(){
    return rollNum;
    }
    
    public ArrayList<Double> getGrades(){
        return grades;
    }
    
    public void addGrade(double grade){
    grades.add(grade);
    }
    
    public double getAverage(){
    if (grades.isEmpty()) {return 0;}
    double sum = 0;
    for(double g: grades){
     sum+= g;
    }
    return sum/grades.size();
    }
    
    public double getHighest(){
    if(grades.isEmpty()){
    return 0;
    }
    double max = grades.get(0);
    for(double g : grades){
    if(g>max){max = g;}
    }
    return max;
    }
    
     public double getLowest(){
    if(grades.isEmpty()){
    return 0;
    }
    double min = grades.get(0);
    for(double g : grades){
    if(g<min){min = g;}
    }
    return min;
    }
    
    
}
