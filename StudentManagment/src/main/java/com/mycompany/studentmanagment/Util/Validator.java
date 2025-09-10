package com.mycompany.studentmanagment.util;

public class Validator {
    final static int CURRENT_YEAR =java.time.Year.now().getValue();

    private static int requiredCourseLen = 8;
    private static int minYear =2000 ;
    private static int maxYear =CURRENT_YEAR ;
   
    private  static int minAge =18 ;
    final private static int maxAge =100 ;

    
    
    
    public static void setMinAge(int minAge) {
        Validator.minAge = minAge;
    }
    public static int setMinAge() {
       return minAge;
    }
    public static void setMaxYear(int maxYear) {
        Validator.maxYear = maxYear;
    }
    public static int getMaxYear() {
        return maxYear;
    }
    public static int getMinYear() {
        return minYear;
    }
    public static void setMinYear(int minYear) {
        Validator.minYear = minYear;
    }
    
    
    
    
    
    public static int getRequiredCourseLen() {
        return requiredCourseLen;
    }
    
    public static void setRequiredCourseLen(int requiredCourseLen) {
        Validator.requiredCourseLen = requiredCourseLen;
    }

    
    public static boolean isValidEmail(String email) {
        // REGEX FOR MATCHING EMAILS -- THANKS FOR COMPILER AND AUTOMATION COURSES +_+ 
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    public static boolean isValidAge(int age) {
        return age >= minAge && age <= maxAge;
    }
    
    public static boolean isValidYear(int year) {
        return year >= minYear && year<= maxYear;
    }

    public static boolean isValidCourseCode(String code) {
      
      return code.length() >= requiredCourseLen;
    }

}