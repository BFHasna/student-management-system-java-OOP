
package com.mycompany.universitystudentmanagementsystem;

public class Result{
    
    private String studentId;
    private String courseCode;
    private int academicYear;
    private int semester;
    private double marks;
    private String grade;
    private double gradePoint;

    public Result(String studentId,String courseCode,int academicYear,int semester,double marks, String grade,double gradePoint){
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.academicYear = academicYear;
        this.semester = semester;
        setMarks(marks);
        this.grade = grade;
        this.gradePoint = gradePoint;
    }
    
    public String getStudentId(){
        return studentId;
    }

    public String getCourseCode(){
        return courseCode;
    }

    public int getAcademicYear(){
        return academicYear;
    }

    public void setAcademicYear(int academicYear){
        this.academicYear = academicYear;
    }

    public int getSemester(){
        return semester;
    }

    public void setSemester(int semester){
        this.semester = semester;
    }

    public double getMarks(){
        return marks;
    }

    public void setMarks(double marks){
        if (marks>=0 && marks<=100){
            this.marks = marks;
        }
        else{
            System.out.println("Marks must be between 0 and 100.");
        }
        
    }

    public String getGrade(){
        return grade;
    }

    public void setGrade(String grade){
        this.grade = grade;
    }

    public double getGradePoint(){
        return gradePoint;
    }

    public void setGradePoint(double gradePoint){
        this.gradePoint = gradePoint;
    }

    
    
    
    
    
}
