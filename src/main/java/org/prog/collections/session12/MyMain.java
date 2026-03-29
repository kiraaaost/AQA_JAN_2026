package org.prog.collections.session12;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyMain {
public static void main(String[] args) {
    Map<Ownner, List<Phone>> phoneOwners = new HashMap<>();

    Ownner david = new Ownner("David");
    Ownner anna = new Ownner("Anna");

    List<Phone> phones = new ArrayList<>();

    phones.add(new Android("Xiaomi 13", "Blue"));
    phones.add(new Android("Samsung S22", "Green"));
    phones.add(new Android("Samsung S21", "Black"));
    phones.add(new Apple("Iphone 13", "Red"));
    phones.add(new Apple("Iphone 15", "Silver"));
    phones.add(new Apple("Iphone 16", "Yellow"));

phoneOwners.putIfAbsent(david, new ArrayList<>());
phoneOwners.get(david).add(phones.get(0));
phoneOwners.get(david).add(phones.get(2));

    phoneOwners.putIfAbsent(anna, new ArrayList<>());
    phoneOwners.get(anna).add(phones.get(1));
    phoneOwners.get(anna).add(phones.get(2));
    phoneOwners.get(anna).add(phones.get(3));

System.out.println(phoneOwners);

}
}
