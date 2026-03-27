package org.prog.session8;

public class MyMain {
public static void main (String[] args) {


        Apple apple = new Apple(null, "White");
        Android android = new Android("Redmi Note 12", null);

 try {
         android.hashCode();
 }   catch (MyPhoneException e){
       System.out.println("oops!");
 }
try {
        apple.equals(new Apple("iphone 13 Pro", "Black"));
}        catch (MyPhoneException e) {
       System.out.println("oops!");
}
}
}
