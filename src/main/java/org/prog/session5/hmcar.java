package org.prog.session5;

public class hmcar {

public String owner;
public String color;
public int mileage;
public String plateNumber;

public void goTO (String destination, int speed){
System.out.println("Car owned by "+ owner + " is going to " + destination +" at " +
        speed + "kh/h");
}
}