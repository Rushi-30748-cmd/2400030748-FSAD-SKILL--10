package com.klef.HibernateHQL;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

import com.klef.HibernateHQL.model.Transport;

public class App
{
public static void main(String[] args)
{
	Configuration cfg = new Configuration();
	cfg.configure();
	SessionFactory sf = cfg.buildSessionFactory();
	Session session = sf.openSession();
	Transaction tx = session.beginTransaction();
	Transport t1 = new Transport(1,"Bus","2026-03-10","Active");
	Transport t2 = new Transport(2,"Train","2026-03-11","Active");
	Transport t3 = new Transport(3,"Flight","2026-03-12","Delayed");
	session.persist(t1);
	session.persist(t2);
	session.persist(t3);
	tx.commit();
	System.out.println("Records Inserted");
	String hql = "from Transport";
	Query<Transport> query = session.createQuery(hql,Transport.class);
	List<Transport> list = query.list();
	for(Transport t : list)
	{
		System.out.println(t.getId()+" "+t.getName()+" "+t.getDate()+" "+t.getStatus());
	}
	session.close();
	sf.close();

}
}