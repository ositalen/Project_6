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

public class ClerkJUnitTestStudent {

    @Test
    public void testGetName() {
        Clerk clerk = new Clerk("Anna", 33, 5, "Clerk", "clerk.jpg");
        assertEquals("Anna", clerk.getName());
    }

    @Test
    public void testGetJob() {
        Clerk clerk = new Clerk("Anna", 33, 5, "Clerk", "clerk.jpg");
        assertEquals("Clerk", clerk.getJob());
    }

    @Test
    public void testToString() {
        Clerk clerk = new Clerk("Anna", 33, 5, "Clerk", "clerk.jpg");
        assertTrue(clerk.toString().contains("Clerk"));
    }
}