package org.example.entity.singleTable;

import javax.persistence.*;

/*

    vehicle : id, name,
    bike : id, carrier
    car : id, door

    vehicle: id, name, carrier, door

    splendor :    1, splendor, 1, null
    alto     :    1, xuv, null, 5

               id, name, kg, liter, product_type
    product :  1, milk, null, 1 litre, liquid
               2, sugar, 1 kg, null, solid
    weight  :
    liter   :

    product : id, name
    weight : id, weight, product_id
    liter  : id, liter, product_id


 */


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "vehicle_type", discriminatorType = DiscriminatorType.STRING)
public abstract class VehicleST {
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
