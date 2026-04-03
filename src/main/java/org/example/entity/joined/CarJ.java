package org.example.entity.joined;

import org.hibernate.annotations.Comment;

import javax.persistence.Entity;

@Entity
public class CarJ extends VehicleJ {
    private int numberOfDoors;

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
}