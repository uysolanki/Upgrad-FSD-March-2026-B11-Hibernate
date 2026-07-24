package com.upgrad.UpgradB11Hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	
    	//System.out.println(factory.isClosed());
    	
    	Session session=factory.openSession();
    	Transaction tx=session.beginTransaction();  //to commit (save) DML queries


    	Student s1=new Student(18,"Paras",78.5);
    	session.save(s1);
    	tx.commit();
    }
}
