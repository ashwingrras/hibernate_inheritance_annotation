package org.example.entity.mappedSuperclass;

import javax.persistence.*;

@MappedSuperclass
public abstract class VehicleMS {
    @Id @GeneratedValue private Long id;
    private String brand;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}
