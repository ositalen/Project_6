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

public class ArenaTestStudent {

    @Test
    public void testGetBuildingType() {
        Arena arena = new Arena("Yellow", 2000, 1000, "arena.jpg");
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    public void testGetColor() {
        Arena arena = new Arena("Yellow", 2000, 1000, "arena.jpg");
        assertEquals("Yellow", arena.getColor());
    }

    @Test
    public void testToString() {
        Arena arena = new Arena("Yellow", 2000, 1000, "arena.jpg");
        assertTrue(arena.toString().contains("Arena"));
    }
}