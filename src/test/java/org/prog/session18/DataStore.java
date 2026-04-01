package org.prog.session18;

import java.util.HashMap;
import java.util.Map;

public class DataStore {

private static Map<String,String> db = new HashMap<>();

public static boolean contains(String model) {
    return db.containsKey(model);
}
public static String getPrice(String model){
    return db.get(model);
}

public static void save(String model, String price) {
db.put(model, price);
}
}
