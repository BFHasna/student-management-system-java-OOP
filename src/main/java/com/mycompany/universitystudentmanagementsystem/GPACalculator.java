
package com.mycompany.universitystudentmanagementsystem;

public class GPACalculator{
    
    public static String getGrade(double marks){
        if(marks>=85){
            return "A";
        }
        else if(marks>=75){
            return "B+";
        }
        else if(marks>=70){
            return "B";
        }
        else if(marks>=65){
            return "C+";
        }
        else if(marks>=60){
            return "C";
        }
        else if(marks>=55){
            return "D+";
        }
        else if(marks>=50){
            return "D";
        }
        else{
            return "E";
        }
    }

    public static double getGradePoint(double marks){
        if(marks>=85){
            return 4.0;
        }
        else if(marks>=75){
            return 3.7;
        }
        else if(marks>=70){
            return 3.3;
        }
        else if(marks>=65){
            return 3.0;
        }
        else if(marks>=60){
            return 2.7;
        }
        else if(marks>=55){
            return 2.3;
        }
        else if(marks>=50){
            return 2.0;
        }
        else {
            return 0.0;
        }
    }

    public static String getAcademicStanding(double overallGpa){
        if(overallGpa>=3.70){
            return "First Class";
        }
        else if(overallGpa>=3.30){
            return "Second Upper";
        }
        else if(overallGpa>=3.00){
            return "Second Lower";
        }
        else if(overallGpa>=2.00){
            return "General Pass";
        }
        else{
            return "Academic Warning";
        }
    }
    
}
