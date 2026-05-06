package com.pluralsight;

public class NameFormatter {
    private String prefix;
    private String firstName;
    private String lastName;
    private String middleName;
    private String suffix;

    private NameFormatter() {
    }


    public static String format(String firstName, String lastName){
        lastName = lastName.trim();
        firstName = firstName.trim();

        return lastName + ", " + firstName;

    }
}
