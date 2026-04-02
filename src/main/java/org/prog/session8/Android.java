package org.prog.session8;

import java.util.Objects;

public class Android implements IPhone {

private String model;
private String color;

public Android(String model, String color) {
      this.model = model;
      this.color = color;
}
@Override
    public void call(String someone) {
System.out.println("Android" + model + " is calling" + someone);
}
@Override
    public void unlockScreen() {
System.out.println("Android" + model + " unlocked with fingerprint");
}
@Override
    public boolean equals(Object o){
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Android android = (Android) o;
    if (model == null || color == null) {
        throw new MyPhoneException("Model or color is null");
    }
        return Objects.equals(model, android.model)  &&
                Objects.equals(color, android.model);
}
@Override
public int hashCode() {
if (model == null || color == null) {
    throw new MyPhoneException("Model or color is null");
}
    return Objects.hash() + color.hashCode();
}
}