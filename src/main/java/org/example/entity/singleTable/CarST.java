package org.example.entity.singleTable;

import javax.persistence.*;

@Entity
@DiscriminatorValue("Car")
public class CarST extends VehicleST {
    private int numberOfDoors;

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
}