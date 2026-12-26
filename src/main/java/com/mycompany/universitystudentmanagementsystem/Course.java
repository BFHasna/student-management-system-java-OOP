
package com.mycompany.universitystudentmanagementsystem;

public class Course{
    
    private String courseCode;
    private String courseName;
    private int credits;
    private int academicYear;
    private int semester;

    public Course(String courseCode,String courseName,int credits,int academicYear,int semester){
        this.courseCode = courseCode;
        this.courseName = courseName;
        setCredits(credits);
        setAcademicYear(academicYear);
        setSemester(semester);
    }

   
    public String getCourseCode(){
        return courseCode;
    }

    public void setCourseCode(String courseCode){
        this.courseCode = courseCode;
    }

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }

    public int getCredits(){
        return credits;
    }

    public void setCredits(int credits){
        if (credits>0){
            this.credits = credits;
        }
        else{
            System.out.println("Credits must be greater than 0.");
        }
    }

    public int getAcademicYear(){
        return academicYear;
    }

    public void setAcademicYear(int academicYear){
        if(academicYear>=1 && academicYear<=4){
            this.academicYear = academicYear;
        }
        else{
            System.out.println("Academic year must be between 1 and 4.");
        }
    }

    public int getSemester(){
        return semester;
    }

    public void setSemester(int semester){
        if(semester==1 || semester==2){
            this.semester = semester;
        }
        else{
            System.out.println("Semester must be 1 or 2.");
        }
    }
    
    
}
