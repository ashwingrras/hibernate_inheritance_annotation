package org.example.entity.mappedSuperclass;

import javax.persistence.Entity;

@Entity
public class CarMS extends VehicleMS {
    private int numberOfDoors;

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
}
