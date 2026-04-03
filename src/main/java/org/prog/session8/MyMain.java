package org.prog.session8;

public class MyMain {

      public static void unlock(IPhone phone){
              phone.unlockScreen();
}
       public static void makeCall(IPhone phone, String name) {
          phone.call(name);
       }
       public static void main(String[] args) {

          Android android = new Android(" Redmi Note 12", "Black");
          Apple apple = new Apple(" 13 Pro", "Silver");

          unlock(android);
          makeCall(android, " Mom");

          unlock(apple);
          makeCall(apple, " Sister");
      }
}
