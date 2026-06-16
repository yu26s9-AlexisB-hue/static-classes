package com.pluralsight;

public class FormatingFactory {
    public static String basicNameFormat(String firstName, String lastName){
//        firstName = "Alexis";
//        lastName = "Barrett";

        return firstName + " " + lastName;

    }

    public static String formalNameFormat(String prefix, String firstName,String middleName, String lastName, String suffix){
        prefix = "Ms.";
        firstName = "Alexis";
        middleName = "S";
        lastName = "Barrett";
        suffix = "PhD";

        return prefix + " " + firstName + " " + middleName + " " + lastName + ", " + suffix;
    }

    public static String fullNameFormat(String firstName, String middleName, String lastName, String suffix){
        firstName = "Alexis";
        middleName = "S";
        lastName = "Barrett";
        suffix = "PhD";

        return firstName + " " + middleName + " " + lastName + ", " + suffix;
    }
}
