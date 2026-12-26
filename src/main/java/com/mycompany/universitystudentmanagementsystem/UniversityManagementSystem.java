
package com.mycompany.universitystudentmanagementsystem;

import java.util.ArrayList;

public class UniversityManagementSystem implements Reportable {
    
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Result> results = new ArrayList<>();

    public void addStudent(Student student){
        for(Student s : students){
            if(s.getStudentId().equalsIgnoreCase(student.getStudentId())){
                System.out.println("Error:Student ID already exists.");
                return;
            }
        }
        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void addCourse(Course course){
        for(Course c : courses){
            if(c.getCourseCode().equalsIgnoreCase(course.getCourseCode())){
                System.out.println("Error:Course code already exists.");
                return;
            }
        }
        courses.add(course);
        System.out.println("Course added successfully.");
    }

    public Student findStudentById(String studentId){
        for(Student s : students){
            if (s.getStudentId().equalsIgnoreCase(studentId)){
               return s;
            }
        }
        return null;
    }

    public Course findCourseByCode(String courseCode){
        for(Course c : courses){
            if(c.getCourseCode().equalsIgnoreCase(courseCode)){
                return c;
            }
        }
        return null;
    }

    public void addMarks(String studentId, String courseCode, double marks){
        Student student = findStudentById(studentId);
        Course course = findCourseByCode(courseCode);

        if(student==null){
            System.out.println("Error:Student not found.");
            return;
        }
        if(course==null){
            System.out.println("Error:Course not found.");
            return;
        }

        for(Result r : results){
            if(r.getStudentId().equalsIgnoreCase(studentId) && r.getCourseCode().equalsIgnoreCase(courseCode)){
                System.out.println("Error:Marks already entered for this course.");
                return;
            }
        }

        String grade = GPACalculator.getGrade(marks);
        double gradePoint = GPACalculator.getGradePoint(marks);

        Result result = new Result(studentId, courseCode, course.getAcademicYear(), course.getSemester(), marks, grade, gradePoint);
        results.add(result);

        System.out.println("Marks added successfully.");
        System.out.println("Grade       : " + grade);
        System.out.println("Grade Point : " + gradePoint);
    }

    public void viewAllStudents(){
        System.out.println(" ");
        System.out.println("===== STUDENT LIST =====");
        System.out.printf("%-12s %-15s %-20s %-6s %-8s\n", "ID", "Name", "Degree Program", "Year", "Semester");
        for(Student s : students){
            System.out.printf("%-12s %-15s %-20s %-6d %-8d\n", s.getStudentId(), s.getName(), s.getDegreeProgram(), s.getCurrentYear(), s.getCurrentSemester());
        }
    }

    public void viewAllCourses(){
        System.out.println(" ");
        System.out.println("===== COURSE LIST =====");
        System.out.printf("%-10s %-20s %-8s %-6s %-8s\n", "Code", "Course Name", "Credits", "Year", "Semester");
        for(Course c : courses){
            System.out.printf("%-10s %-20s %-8d %-6d %-8d\n", c.getCourseCode(), c.getCourseName(), c.getCredits(), c.getAcademicYear(), c.getSemester());
        }
    }

    @Override
    public void generateReport(String studentId){
        Student student = findStudentById(studentId);
        if(student==null){
            System.out.println("Error:Student not found.");
            return;
        }
        
        System.out.println(" ");
        System.out.println("===== STUDENT ACADEMIC REPORT =====");
        System.out.println("Student ID : " + student.getStudentId());
        System.out.println("Name : " + student.getName());
        System.out.println("Degree Program : " + student.getDegreeProgram());

        double totalPoints = 0;
        int totalCredits = 0;

        for(Result r : results){
            if(r.getStudentId().equalsIgnoreCase(studentId)){
                Course c = findCourseByCode(r.getCourseCode());
                if(c != null){
                    totalPoints += r.getGradePoint() * c.getCredits();
                    totalCredits += c.getCredits();
                    System.out.printf("CourseCode : %-10s, CourseName: %-18s, Credits: %-6d, Marks: %-6.1f, Grade: %-5s, GradePoint: %-4.1f\n",r.getCourseCode(), c.getCourseName(), c.getCredits(), r.getMarks(), r.getGrade(), r.getGradePoint());
                }
            }
        }

        double gpa = totalCredits > 0 ? totalPoints / totalCredits : 0.0;
        System.out.printf("Overall GPA : %.2f\n", gpa);
        System.out.println("Academic Standing : " + GPACalculator.getAcademicStanding(gpa));
    }
    
    public void saveData(){
        FileManager.saveStudents(students);
        FileManager.saveCourses(courses);
        FileManager.saveResults(results);
    }

    public void loadData(){
        this.students = FileManager.loadStudents();
        this.courses = FileManager.loadCourses();
        this.results = FileManager.loadResults();
    }
}