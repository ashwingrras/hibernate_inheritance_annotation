package org.example.entity.mappedSuperclass;

import javax.persistence.Entity;

@Entity
public class BikeMS extends VehicleMS {
    private boolean hasCarrier;

    public boolean isHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }
}