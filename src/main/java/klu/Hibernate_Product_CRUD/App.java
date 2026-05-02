package klu.Hibernate_Product_CRUD;

import org.hibernate.Session;
import klu.Hibernate_Product_CRUD.util.HibernateUtil;

public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");

        Session session = HibernateUtil.getSessionFactory().openSession();
        session.close();

        System.out.println("Hibernate connected successfully");
    }
}
