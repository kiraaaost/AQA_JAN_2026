package org.prog.session6;

public class Truckhm {

    public String model;
    public String name;
    public String plateNumber;

    public void delivery(String from, String to) {
        System.out.println("Delivering " + from + " to " + to + " by " + name);
    }
public String getInfo() {
return "Owner: " +name+ ",Model: " +model+ ",Plate: "
+ plateNumber;
    }
}
