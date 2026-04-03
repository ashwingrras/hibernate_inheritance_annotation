package org.example.entity.singleTable;

import javax.persistence.*;

@Entity @DiscriminatorValue("Bike")
public class BikeST extends VehicleST {
    private boolean hasCarrier;

    public boolean isHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }
}
