package org.example;

import java.sql.SQLOutput;

public class App {
    public static void main( String[] args) {
        System.out.println("hello maven");
        System.out.println("this is the real world example");
        int a = 5;
        int b = 10;
        System.out.println("sum of " + a + " and " + b + "is" + sum(a, b));
    }
    public static int sum(int x,int y){
        return x+y;
    }

}
