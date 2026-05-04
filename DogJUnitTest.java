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

public class DogJUnitTest {

    private Dog dog;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        dog = new Dog("Buddy", 3, "Canine", "Black", "images/dog.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testGetName() {
        assertEquals("Buddy", dog.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(3, dog.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Canine", dog.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Black", dog.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/dog.png", dog.getImagePath());
    }

    @Test
    public void testToString() {
        String expected =
            "Dog [Name: Buddy, Age: 3, Species: Canine, Color: Black]";
        assertEquals(expected, dog.toString());
    }

    // ===== makeSound TEST (portable) =====
    @Test
    public void testMakeSound() {
        dog.makeSound();
        assertEquals("Bark!" + System.lineSeparator(),
                     outputStream.toString());
    }

    // ===== move TEST (portable, matches extra newline) =====
    @Test
    public void testMove() {
        dog.move();

        String output = outputStream.toString()
                                    .replace("\r\n", "\n");

        assertEquals("Walks around.\n\n", output);
    }
}
