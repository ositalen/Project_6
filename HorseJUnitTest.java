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

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HorseJUnitTest {

    private Horse horse;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        horse = new Horse("Spirit", 4, "Mustang", "Brown", "images/horse.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    // ===== GETTER TESTS =====
    @Test
    public void testGetName() {
        assertEquals("Spirit", horse.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(4, horse.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Mustang", horse.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Brown", horse.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/horse.png", horse.getImagePath());
    }

    // ===== toString TEST =====
    @Test
    public void testToString() {
        String expected = "Horse [Name: Spirit, Age: 4, Species: Mustang, Color: Brown]";
        assertEquals(expected, horse.toString());
    }

    // ===== makeSound TEST =====
    @Test
    public void testMakeSound() {
        horse.makeSound();
        assertTrue(outputStream.toString().contains("Neigh!"));
    }

    // ===== move TEST =====
    @Test
    public void testMove() {
        horse.move();
        assertTrue(outputStream.toString().contains("Gallops."));
    }
}
