package org.example.entity.tablePerClass;

import javax.persistence.Entity;

@Entity
public class CarTPC extends VehicleTPC {
    private int numberOfDoors;

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
}
