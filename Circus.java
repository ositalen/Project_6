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

import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> myAnimals;
    private List<Person> myPeople;
    private List<Building> myBuildings;

    public Circus() {
        myAnimals = new ArrayList<>();
        myPeople = new ArrayList<>();
        myBuildings = new ArrayList<>();
    }

    public void addBuilding(Building building) {
        if (building != null) {
            myBuildings.add(building);
        }
    }

    public void addPerson(Person person) {
        if (person != null) {
            myPeople.add(person);
        }
    }

    public void addAnimal(Animal animal) {
        if (animal != null) {
            myAnimals.add(animal);
        }
    }

    public void displayAllBuildings() {
        displayBuildingsList();
    }

    public void displayAllPersons() {
        displayPeopleList();
    }

    public void displayAllAnimals() {
        displayAnimalsList();
    }

    public void sortAnimalsByAge() {
        for (int start = 0; start < myAnimals.size() - 1; start++) {
            int minIndex = findYoungestIndex(start);
            swapAnimals(start, minIndex);
        }
    }

    public void sortAnimalsByName() {
        for (int start = 0; start < myAnimals.size() - 1; start++) {
            int minIndex = findAlphabeticalIndex(start);
            swapAnimals(start, minIndex);
        }
    }

    public Animal searchAnimalByName(String targetName) {
        if (targetName == null) {
            return null;
        }

        for (int i = 0; i < myAnimals.size(); i++) {
            Animal currentAnimal = myAnimals.get(i);
            if (currentAnimal.getName().equalsIgnoreCase(targetName)) {
                return currentAnimal;
            }
        }
        return null;
    }

    public List<Animal> getAnimals() {
        return myAnimals;
    }

    public List<Person> getPersons() {
        return myPeople;
    }

    public List<Building> getBuildings() {
        return myBuildings;
    }

    private void displayAnimalsList() {
        for (Animal animal : myAnimals) {
            System.out.println(animal);
        }
    }

    private void displayPeopleList() {
        for (Person person : myPeople) {
            System.out.println(person);
        }
    }

    private void displayBuildingsList() {
        for (Building building : myBuildings) {
            System.out.println(building);
        }
    }

    private int findYoungestIndex(int startIndex) {
        int minIndex = startIndex;

        for (int i = startIndex + 1; i < myAnimals.size(); i++) {
            if (myAnimals.get(i).getAge() < myAnimals.get(minIndex).getAge()) {
                minIndex = i;
            }
        }
        return minIndex;
    }

    private int findAlphabeticalIndex(int startIndex) {
        int minIndex = startIndex;

        for (int i = startIndex + 1; i < myAnimals.size(); i++) {
            if (myAnimals.get(i).getName().compareToIgnoreCase(myAnimals.get(minIndex).getName()) < 0) {
                minIndex = i;
            }
        }
        return minIndex;
    }

    private void swapAnimals(int firstIndex, int secondIndex) {
        if (firstIndex != secondIndex) {
            Animal temp = myAnimals.get(firstIndex);
            myAnimals.set(firstIndex, myAnimals.get(secondIndex));
            myAnimals.set(secondIndex, temp);
        }
    }
}