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
public class Horse implements Animal {
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Horse(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    public void makeSound() {
        System.out.println("Neigh!");
    }

    @Override
    public void move() {
        System.out.println("Gallops.\n");
    }

    // ===== GETTERS =====
    @Override
    public String getName() { return name; }

    @Override
    public int getAge() { return age; }

    @Override
    public String getSpecies() { return species; }

    @Override
    public String getColor() { return color; }

    @Override
    public String getImagePath() { return imagePath; }

    @Override
    public String toString() {
        return String.format("Horse [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
    }
}
