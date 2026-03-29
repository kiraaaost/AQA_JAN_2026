package org.prog.collections.session12;

public class Phone {
protected String model;
protected String color;

public Phone(String model, String color) {
    this.model = model;
    this.color = color;
}
@Override
    public String toString(){
    return model + "("+ color +")";
}
}
