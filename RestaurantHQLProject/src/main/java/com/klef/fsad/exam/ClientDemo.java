package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx1 = session.beginTransaction();

        Restaurant r1 = new Restaurant("Paradise", new Date(), "Open", "Hyderabad", 4.5);
        session.save(r1);

        tx1.commit();
        System.out.println("Record Inserted!");

        Transaction tx2 = session.beginTransaction();

        String hql = "update Restaurant set name=:name, status=:status where id=:id";
        Query query = session.createQuery(hql);

        query.setParameter("name", "Bawarchi");
        query.setParameter("status", "Closed");
        query.setParameter("id", 1);

        int result = query.executeUpdate();

        tx2.commit();

        System.out.println("Updated Rows: " + result);

        session.close();
        sf.close();
    }
}
