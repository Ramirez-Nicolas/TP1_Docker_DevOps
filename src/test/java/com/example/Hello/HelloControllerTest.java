package com.example.Hello;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloControllerTest {

    @Test
    public void testSayHello() {
        HelloController controller = new HelloController();
        String result = controller.sayHello();
        assertEquals("Hello DevOps", result);
    }
}