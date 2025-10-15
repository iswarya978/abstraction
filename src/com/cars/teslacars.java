package com.cars;

public class teslacars implements maruthicars {

    public void addmethods(int a, int b) {
        System.out.println(a + b);
    }
    
    public void addmethods(int a, int b, int c) {
    	System.out.println(a+b+c);
    }

    public static void main(String[] args) {
        teslacars c = new teslacars();
        c.addmethods(10, 20); // Corrected argument types
        c.addmethods(40, 10, 30);
    }
}
