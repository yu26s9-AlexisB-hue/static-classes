package com.pluralsight;

public class Main {
    public static void main(){

        System.out.println(FormatingFactory.formalNameFormat("prefix", "firstName", "middleName", "lastName","suffix"));
        System.out.println(FormatingFactory.fullNameFormat("firstName", "middleName","lastName", "suffix"));
        System.out.println(FormatingFactory.basicNameFormat("firsName", "lastName"));
    }
}
