package com.klef.fsad.exam;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        // I. Insert records using persistent object
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Transport t1 = new Transport();
        t1.setName("Suhani Express");
        t1.setDate(new Date());
        t1.setStatus("Closed");
        t1.setVehicleType("Truck");
        t1.setCapacity(500);


        session.persist(t1);

        tx.commit();
        session.close();
        System.out.println("Records inserted successfully");

        // Display all records
        session = factory.openSession();
        List<Transport> list = session.createQuery("FROM Transport", Transport.class).list();
        for (Transport t : list) {
            System.out.println(t.getId() + " | " + t.getName() + " | " + t.getDate() + " | " + t.getStatus());
        }
        session.close();

        // II. Update Name and Status based on ID using HQL with named parameters
        session = factory.openSession();
        tx = session.beginTransaction();

        session.createQuery("UPDATE Transport SET name = :newName, status = :newStatus WHERE id = :transportId")
                .setParameter("newName", "City Express Deluxe")
                .setParameter("newStatus", "Inactive")
                .setParameter("transportId", 1)
                .executeUpdate();

        tx.commit();
        session.close();
        System.out.println("Record updated successfully");

        // Display after update
        session = factory.openSession();
        list = session.createQuery("FROM Transport", Transport.class).list();
        for (Transport t : list) {
            System.out.println(t.getId() + " | " + t.getName() + " | " + t.getDate() + " | " + t.getStatus());
        }
        session.close();

        factory.close();
    }
}
