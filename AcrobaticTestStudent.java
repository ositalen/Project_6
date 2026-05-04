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

public class AcrobaticTestStudent {

    @Test
    public void testGetName() {
        Acrobatic acrobatic = new Acrobatic("Stefaniia", 23, 2, "Acrobat", "acrobat.jpg");
        assertEquals("Stefaniia", acrobatic.getName());
    }

    @Test
    public void testGetYearsWorked() {
        Acrobatic acrobatic = new Acrobatic("Stefaniia", 23, 2, "Acrobat", "acrobat.jpg");
        assertEquals(2, acrobatic.getYearsWorked());
    }

    @Test
    public void testToString() {
        Acrobatic acrobatic = new Acrobatic("Stefaniia", 23, 2, "Acrobat", "acrobat.jpg");
        assertTrue(acrobatic.toString().contains("Acrobatic"));
    }
}