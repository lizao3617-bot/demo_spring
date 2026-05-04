package com.example.demo.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MasterTest {

    @Test
    void testMaster() {
        Master master = new Master();
        master.setId(1L);
        master.setFullName("Иванова Анна");
        master.setPosition("Парикмахер");
        master.setPhone("+7-999-123-45-67");

        assertEquals(1L, master.getId());
        assertEquals("Иванова Анна", master.getFullName());
        assertEquals("Парикмахер", master.getPosition());
        assertEquals("+7-999-123-45-67", master.getPhone());
    }
}