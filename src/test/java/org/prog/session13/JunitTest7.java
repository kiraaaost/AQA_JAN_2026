package org.prog.session13;

import org.junit.jupiter.api.Assertions;
import org.testng.annotations.Test;

public class JunitTest7 {

@Test
    public void testModelNumber(){
    Apple apple = new Apple();

    Assertions.assertTrue(apple.modelNumber >= 3);
}
}
