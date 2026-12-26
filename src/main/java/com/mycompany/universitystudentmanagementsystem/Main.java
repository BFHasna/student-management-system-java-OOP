package com.mycompany.universitystudentmanagementsystem;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        
        UniversityManagementSystem system = new UniversityManagementSystem();
        
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while(running){
            System.out.println(" ");
            System.out.println("===== UNIVERSITY STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Student ");
            System.out.println("2. View All Student ");
            System.out.println("3. Search Student by ID ");
            System.out.println("4. Add Course ");
            System.out.println("5. View All Courses ");
            System.out.println("6. Add Marks for a Student ");
            System.out.println("7. Generate Student Report ");
            System.out.println("8. Save Data to Files ");
            System.out.println("9. Load Data from Files ");
            System.out.println("10. Exit ");
            System.out.print("Enter your choice: ");

            try{
                int choice = scanner.nextInt();
                scanner.nextLine(); 

                switch(choice){
                    case 1:
                        System.out.print("Enter Student ID: ");
                        String id = scanner.nextLine();
                        
                        System.out.print("Enter Reg No: ");
                        String reg = scanner.nextLine();
                        
                        System.out.print("Enter Index No: ");
                        String index = scanner.nextLine();
                        
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        
                        System.out.print("Enter Degree: ");
                        String degree = scanner.nextLine();
                        
                        System.out.print("Enter Year: ");
                        int yr = scanner.nextInt();
                        
                        System.out.print("Enter Semester: ");
                        int sem = scanner.nextInt();
                        scanner.nextLine();
                        
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        system.addStudent(new Student(id, reg, index, name, degree, yr, sem, email));
                        break;
                        
                    case 2:
                        system.viewAllStudents();
                        break;
                        
                    case 3:
                        System.out.print("Enter Student ID: ");
                        Student s = system.findStudentById(scanner.nextLine());
                        
                        if(s != null){
                            System.out.println("Found: " + s.getName() + " (" + s.getDegreeProgram() + ")");
                        } 
                        else{
                            System.out.println("Student not found.");
                        }
                        break;
                        
                    case 4:
                        System.out.print("Enter Course Code: ");
                        String code = scanner.nextLine();
                        
                        System.out.print("Enter Course Name: ");
                        String cName = scanner.nextLine();
                        
                        System.out.print("Enter Credits: ");
                        int cr = scanner.nextInt();
                        
                        System.out.print("Enter Academic Year: ");
                        int cYr = scanner.nextInt();
                        
                        System.out.print("Enter Semester: ");
                        int cSem = scanner.nextInt();

                        system.addCourse(new Course(code, cName, cr, cYr, cSem));
                        break;
                        
                    case 5:
                        system.viewAllCourses();
                        break;
                        
                    case 6:
                        System.out.print("Enter Student ID: ");
                        String stId = scanner.nextLine();
                        
                        System.out.print("Enter Course Code: ");
                        String cCode = scanner.nextLine();
                        
                        System.out.print("Enter Marks: ");
                        double marks = scanner.nextDouble();

                        system.addMarks(stId, cCode, marks);
                        break;
                        
                    case 7:
                        System.out.print("Enter Student ID: ");
                        system.generateReport(scanner.nextLine());
                        break;
                        
                    case 8:
                        system.saveData();
                        break;

                    case 9:
                        system.loadData();
                        break;

                    case 10:
                        running = false;
                        System.out.println("Exiting System.");
                        break;
                        
                    default:
                        System.out.println("Invalid choice. Enter a number between 1 and 10.");
                }
            } 
            catch(Exception e){
                System.out.println("Error:Invalid input format.Please try again.");
                scanner.nextLine(); 
            }
        }
        scanner.close();
    }
}