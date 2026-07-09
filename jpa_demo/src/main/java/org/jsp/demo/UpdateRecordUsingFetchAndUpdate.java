package org.jsp.demo;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecordUsingFetchAndUpdate {
public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction etran = em.getTransaction();
	etran.begin();
	System.out.println("Enter the Primary Key");
	Dept d = em.find(Dept.class, new Scanner(System.in).nextInt());
	if(d!=null) {
		d.setDname("IT Support");
		etran.commit();
	}
	else {
		System.err.println("No Records Found");
	}
}
}
