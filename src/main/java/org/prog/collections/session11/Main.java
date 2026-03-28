package org.prog.collections.session11;

import java.util.ArrayList;
import java.util.List;

public class Main {
public  static  void main(String[] agrs) {
    List<Android> androids = new ArrayList<>();
    List<Apple> apples = new ArrayList<>();


     androids.add(new Android("S1", "Blue"));
     androids.add(new Android("S2", "Green"));
     androids.add(new Android("S3", "Yellow"));
     androids.add(new Android("S4", "Red"));
     androids.add(new Android("S5", "Black"));
     androids.add(new Android("S6", "Gray"));
     androids.add(new Android("S7", "Pink"));
     androids.add(new Android("S8", "White"));
     androids.add(new Android("S9", "Orange"));
     androids.add(new Android("S10", "Purple"));

     apples.add(new Apple("i11", "Gold"));
     apples.add(new Apple("i12", "White"));
     apples.add(new Apple("i13", "Green"));
     apples.add(new Apple("i14", "Red"));
     apples.add(new Apple("i15", "Yellow"));
     apples.add(new Apple("i16", "Black"));
     apples.add(new Apple("i17", "Brow"));
     apples.add(new Apple("i18", "Purple"));
     apples.add(new Apple("i19", "Silver"));
     apples.add(new Apple("i10", "Lime"));


     boolean hasPinkAndroid = false;
     boolean hasGoldAndroid = false;

     for (Android a : androids){
         if (a.getColor().equals("pink")) hasPinkAndroid = true;
         if (a.getColor().equals("gold")) hasPinkAndroid = true;
     }
 System.out.println("Gold apple:" + hasGoldAndroid);
 System.out.println("Pink apple:" + hasGoldAndroid );
}
}
