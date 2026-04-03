package org.example.entity.joined;

import javax.persistence.Entity;

@Entity
public class BikeJ extends VehicleJ {
    private boolean hasCarrier;

    public boolean isHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }
}
