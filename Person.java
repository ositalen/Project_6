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


public abstract class Person {
    private String name;
    private int age;
    private int yearsWorked;
    private String job;
    private String imagePath; 

    public Person(String name, int age, int yearsWorked, String job, String imagePath) {
        this.name = name;
        this.age = age;
        this.yearsWorked = yearsWorked;
        this.job = job;
        this.imagePath = imagePath;  // NEW
    }

    //Getter methods
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getYearsWorked() { return yearsWorked; }
    public String getJob() { return job; }
    public String getImagePath() { return imagePath; }  

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Job: " + job + ", Years Worked: " + yearsWorked;
    }
}
