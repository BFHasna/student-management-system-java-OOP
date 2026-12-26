
package com.mycompany.universitystudentmanagementsystem;

import java.io.*;
import java.util.ArrayList;

public class FileManager{

    public static void saveStudents(ArrayList<Student> students){
        
        try(PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))){
            for(Student s : students){
                writer.println(s.getStudentId() + "," + s.getRegistrationNumber() + "," + s.getIndexNumber() + "," + s.getName() + "," + s.getDegreeProgram() + "," + s.getCurrentYear() + "," + s.getCurrentSemester() + "," + s.getEmail());
            }
            System.out.println("Students saved successfully.");
        } 
        catch(IOException e){
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    public static ArrayList<Student> loadStudents(){
        ArrayList<Student> list = new ArrayList<>();
        File file = new File("students.txt");
        
        if(!file.exists()){
            return list;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] p = line.split(",");
                if(p.length == 8){
                    list.add(new Student(p[0], p[1], p[2], p[3], p[4], Integer.parseInt(p[5]), Integer.parseInt(p[6]), p[7]));
                }
            }
            System.out.println("Students loaded successfully.");
        } 
        catch(Exception e){
            System.out.println("Error loading students: " + e.getMessage());
        }
        return list;
    }

    public static void saveCourses(ArrayList<Course> courses){
        try(PrintWriter writer = new PrintWriter(new FileWriter("courses.txt"))){
            for(Course c : courses){
                writer.println(c.getCourseCode() + "," + c.getCourseName() + "," + c.getCredits() + "," + c.getAcademicYear() + "," + c.getSemester());
            }
            System.out.println("Courses saved successfully.");
        } 
        catch(IOException e){
            System.out.println("Error saving courses: " + e.getMessage());
        }
    }

    public static ArrayList<Course> loadCourses(){
        
        ArrayList<Course> list = new ArrayList<>();
        File file = new File("courses.txt");
        
        if(!file.exists()){
            return list;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] p = line.split(",");
                
                if(p.length== 5){
                    list.add(new Course(p[0], p[1], Integer.parseInt(p[2]),Integer.parseInt(p[3]), Integer.parseInt(p[4])));
                }
            }
            System.out.println("Courses loaded successfully.");
        } 
        catch(Exception e){
            System.out.println("Error loading courses: " + e.getMessage());
        }
        return list;
    }

    public static void saveResults(ArrayList<Result> results){
        
        try(PrintWriter writer = new PrintWriter(new FileWriter("results.txt"))){
            for(Result r : results){
                writer.println(r.getStudentId() + "," + r.getCourseCode() + "," + r.getAcademicYear() + "," + r.getSemester() + "," + r.getMarks() + "," + r.getGrade() + "," + r.getGradePoint());
            }
            System.out.println("Results saved successfully.");
        } 
        catch(IOException e){
            System.out.println("Error saving results: " + e.getMessage());
        }
    }

    public static ArrayList<Result> loadResults(){
        
        ArrayList<Result> list = new ArrayList<>();
        File file = new File("results.txt");
        
        if(!file.exists()){
            return list;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] p = line.split(",");
                if(p.length==7){
                    list.add(new Result(p[0], p[1], Integer.parseInt(p[2]),Integer.parseInt(p[3]), Double.parseDouble(p[4]), p[5], Double.parseDouble(p[6])));
                }
            }
            System.out.println("Results loaded successfully.");
        } 
        catch(Exception e){
            System.out.println("Error loading results: " + e.getMessage());
        }
        return list;
    }
}