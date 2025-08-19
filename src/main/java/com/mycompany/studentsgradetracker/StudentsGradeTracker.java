

package com.mycompany.studentsgradetracker;
import java.util.ArrayList;
import java.util.Scanner;
public class StudentsGradeTracker {
    
    private static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    public static void addStudent(){
        System.out.print("Enter Student name: ");
        String name = input.nextLine();
        System.out.print("Enter Student Roll number: ");
        int rollNum = input.nextInt();
        students.add(new Student(name,rollNum));
        System.out.println("Student Added Sucessfully!");
    }
    
    public static void addGradeToStudent(){
    if(students.isEmpty()){
        System.out.println("No Students Available.");
        return;
    }
        System.out.println("Select Student:");
        for(int i = 0; i< students.size();i++){
            System.out.println((i+1) + ". " + students.get(i).getName() + " " + (students.get(i).getRollNumber()));            
        }
        System.out.print("Enter number: ");
        int idx = input.nextInt() -1;
        
        if(idx <0 || idx> students.size()){
            System.out.println("Invalid Choice");
            return;
        }
        
        System.out.println("Enter grade (0-100)");
        double grade = input.nextInt();
        students.get(idx).addGrade(grade);
        
        System.out.println("Grade added successfully!");
        
    }
    
    public static void showReport(){
    if(students.isEmpty()){
        System.out.println("No students available.");
        return;
    }
     System.out.println("\n===== Student Report =====");
        for (Student s : students) {
            System.out.println("\nStudent: " + s.getName());
            System.out.println("Roll Number: "+ s.getRollNumber());
            System.out.println("Grades: " + s.getGrades());
             System.out.printf("Average: %.2f%n", s.getAverage());
            System.out.println("Highest: " + s.getHighest());
            System.out.println("Lowest: " + s.getLowest());
    }
    
    }
    
    public static void main(String[] args) {
        
        int choice;
        
         do {
            System.out.println("\n===== Student Grades Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade to Student");
            System.out.println("3. Show Summary Report");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGradeToStudent();
                    break;
                case 3:
                    showReport();
                    break;
                case 4:
                    System.out.println("Exiting program... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
