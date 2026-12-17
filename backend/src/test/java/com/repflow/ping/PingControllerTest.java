package com.repflow.ping;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PingControllerTest {

    @Test
    void deveResponderPong() {
        PingController controller = new PingController();
        assertEquals("pong", controller.ping());
    }
}