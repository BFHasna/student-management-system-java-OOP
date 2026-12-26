
package com.mycompany.universitystudentmanagementsystem;

public class Student extends Person{
    
    private String studentId;
    private String registrationNumber;
    private String indexNumber;
    private String degreeProgram;
    private int currentYear;
    private int currentSemester;

    public Student(String studentId,String registrationNumber,String indexNumber,String name,String degreeProgram,int currentYear,int currentSemester,String email){
        super(name,email);
        this.studentId = studentId;
        this.registrationNumber = registrationNumber;
        this.indexNumber = indexNumber;
        this.degreeProgram = degreeProgram;
        this.currentYear = currentYear;
        this.currentSemester = currentSemester;
    }

    public String getStudentId(){
        return studentId;
    }

    public void setStudentId(String studentId){
        this.studentId = studentId;
    }

    public String getRegistrationNumber(){
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber){
        this.registrationNumber = registrationNumber;
    }

    public String getIndexNumber(){
        return indexNumber;
    }

    public void setIndexNumber(String indexNumber){
        this.indexNumber = indexNumber;
    }

    public String getDegreeProgram(){
        return degreeProgram;
    }

    public void setDegreeProgram(String degreeProgram){
        this.degreeProgram = degreeProgram;
    }

    public int getCurrentYear(){
        return currentYear;
    }

    public void setCurrentYear(int currentYear){
        this.currentYear = currentYear;
    }

    public int getCurrentSemester(){
        return currentSemester;
    }

    public void setCurrentSemester(int currentSemester){
        this.currentSemester = currentSemester;
    }

    
    
}
