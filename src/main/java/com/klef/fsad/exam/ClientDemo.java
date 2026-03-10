package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{

public static void main(String[] args)
{

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");
cfg.addAnnotatedClass(Restaurant.class);

SessionFactory factory = cfg.buildSessionFactory();
Session session = factory.openSession();

/* INSERT RECORD */

Transaction t1 = session.beginTransaction();

Restaurant r = new Restaurant();

r.setName("Food Palace");
r.setDate(new Date());
r.setStatus("Open");
r.setLocation("Hyderabad");
r.setRating(4.5);

session.save(r);

t1.commit();

System.out.println("Restaurant Inserted");

/* HQL UPDATE */

Transaction t2 = session.beginTransaction();

Query q = session.createQuery(
"update Restaurant set name=:name,status=:status where id=:id");

q.setParameter("name","Royal Restaurant");
q.setParameter("status","Closed");
q.setParameter("id",1);

int result = q.executeUpdate();

t2.commit();

System.out.println(result + " Record Updated");

session.close();
factory.close();

}

}