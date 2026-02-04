package lec8_ObjectAndClass.example1;

import java.util.*;

public class car {

    private String model;
    private int year;

    public car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    public void displayDetails() {
        System.out.println("Car model: " + model + ", Year: " + year);
    }
}

