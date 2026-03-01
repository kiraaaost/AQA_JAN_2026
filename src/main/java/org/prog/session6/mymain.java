package org.prog.session6;

public class mymain {
    public static void main(String[] args) {

Truckhm truck1 = new Truckhm();
truck1.name = "Kira";
truck1.model = "Mercedes";
truck1.plateNumber = "AA0709II";

        truck1.delivery("Dnipro", "Kiev");

        String info = truck1.getInfo();
        System.out.println(info);


}
 }