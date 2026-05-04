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

public class TicketingOfficeTestStudent {

    @Test
    public void testGetBuildingType() {
        TicketingOffice office = new TicketingOffice("White", 62, 54, "office.jpg");
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    public void testGetColor() {
        TicketingOffice office = new TicketingOffice("Pink", 62, 54, "office.jpg");
        assertEquals("Pink", office.getColor());
    }

    @Test
    public void testToString() {
        TicketingOffice office = new TicketingOffice("Pink", 62, 54, "office.jpg");
        assertTrue(office.toString().contains("Ticketing"));
    }
}