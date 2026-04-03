package org.example.entity.tablePerClass;

import javax.persistence.Entity;

@Entity
public class BikeTPC extends VehicleTPC {
    private boolean hasCarrier;

    public boolean isHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }
}
