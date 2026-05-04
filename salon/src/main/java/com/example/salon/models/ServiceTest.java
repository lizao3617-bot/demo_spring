package com.example.salon.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    @Test
    void testService() {
        Service service = new Service();
        service.setName("Стрижка");
        assertEquals("Стрижка", service.getName());
    }
}