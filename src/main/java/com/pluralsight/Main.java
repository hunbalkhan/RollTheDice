package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        roll();

    }


    // Roll the dice
    private static void roll(){
        int randomNumber = (int)(Math.random() * 6) + 1;
        System.out.println(randomNumber);
    }
}