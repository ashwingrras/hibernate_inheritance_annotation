package org.example;

import org.example.entity.singleTable.*;
import org.example.entity.joined.*;
import org.example.entity.tablePerClass.*;
import org.example.entity.mappedSuperclass.*;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {
    static void main() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Single Table
        /*CarST carST = new CarST();
        carST.setBrand("Toyota");
        carST.setNumberOfDoors(4);
        session.persist(carST);

        BikeST bikeST = new BikeST();
        bikeST.setBrand("Yamaha");
        bikeST.setHasCarrier(true);
        session.persist(bikeST);*/

        // Joined
        /*CarJ carJ = new CarJ();
        carJ.setBrand("Honda");
        carJ.setNumberOfDoors(2);
        session.persist(carJ);

        BikeJ bikeJ = new BikeJ();
        bikeJ.setBrand("Suzuki");
        bikeJ.setHasCarrier(false);
        session.persist(bikeJ);*/

        // Table per Class
        /*CarTPC carTPC = new CarTPC();
        carTPC.setBrand("Ford");
        carTPC.setNumberOfDoors(5);
        session.persist(carTPC);

        BikeTPC bikeTPC = new BikeTPC();
        bikeTPC.setBrand("KTM");
        bikeTPC.setHasCarrier(true);
        session.persist(bikeTPC);*/

        // Mapped Superclass
        /*CarMS carMS = new CarMS();
        carMS.setBrand("Chevrolet");
        carMS.setNumberOfDoors(3);
        session.persist(carMS);

        BikeMS bikeMS = new BikeMS();
        bikeMS.setBrand("Hero");
        bikeMS.setHasCarrier(true);
        session.persist(bikeMS);*/

        tx.commit();
        session.close();
        System.out.println("inheritance successfully!");

    }
}
