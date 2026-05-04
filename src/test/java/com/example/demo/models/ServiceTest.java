package com.example.demo.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {

    @Test
    void testService() {
        Service service = new Service();
        service.setId(1L);
        service.setName("Стрижка");
        service.setCost(1500.0);
        service.setDuration(60);

        assertEquals(1L, service.getId());
        assertEquals("Стрижка", service.getName());
        assertEquals(1500.0, service.getCost());
        assertEquals(60, service.getDuration());
    }
}