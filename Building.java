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

public interface Building {
	
    void setSize(double length, double width);

    double getLength();

    double getWidth();

    void setColor(String color);

    String getColor();

    void setBuildingType(String type);

    String getBuildingType();
    
    String getImagePath();

}
