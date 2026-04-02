package org.prog.session8;

public class MyMain {
public static void main (String[] args) {


        Apple apple = new Apple(" 13 Pro", "White");
        Android android = new Android(" Redmi Note 12", "Blue");

        android.unlockScreen();
        android.call(" Mom");

        apple.unlockScreen();
        apple.call(" Sister");
    }
}