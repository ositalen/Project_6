/*

* Class: CMSC203
* Instructor: Professor Grigoriy Grinberg
* Description: This project models a circus system with animals, people, and buildings.
* It allows adding and displaying data, sorting animals by age and name,
* searching for animals, and generating tickets using a GUI application.
* Due: 5/4/2026
* Platform/compiler: Eclipse IDE / Java
* I pledge that I have completed the programming
* assignment independently. I have not copied the code
* from a student or any source. I have not given my code
* to any student.
* Print your Name here: Olha Sitalenko
  */
package BobsCircus;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LionJUnitTestStudent {

    @Test
    public void testGetName() {
        Lion lion = new Lion("Pirate", 2, "rowring?", "Golden", "lion.jpg");
        assertEquals("Pirate", lion.getName());
    }

    @Test
    public void testGetColor() {
        Lion lion = new Lion("Pirate", 2, "rowring?", "Golden", "lion.jpg");
        assertEquals("Golden", lion.getColor());
    }

    @Test
    public void testToString() {
        Lion lion = new Lion("Rex", 2, "rowring?", "Orange", "lion.jpg");
        assertTrue(lion.toString().contains("Rex"));
    }
}
