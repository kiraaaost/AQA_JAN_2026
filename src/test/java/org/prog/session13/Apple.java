package org.prog.session13;

import org.junit.jupiter.api.MethodOrderer;

import java.util.Random;

public class Apple {

public int modelNumber;

public Apple(){
    Random random = new Random();
    modelNumber = random.nextInt(3) +3;
}
}
