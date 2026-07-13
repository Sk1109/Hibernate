package org.jsp.demo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CreateDepartment {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction etran = em.getTransaction();
		etran.begin();
		Dept d = new Dept();
		d.setDname("Pantry");
		d.setLoc("Koramangla");
		em.persist(d);
		etran.commit();

		//Multiple Records
		etran.begin();
		
		Dept d1 = new Dept();
		d1.setDname("R&D");
		d1.setLoc("ChurchStreet");
		em.persist(d1);
		etran.commit();

		Dept d2 = new Dept();
		d2.setDname("HR");
		d2.setLoc("Whitefield");
		em.persist(d2);

		Dept d3 = new Dept();
		d3.setDname("Finance");
		d3.setLoc("MG Road");
		em.persist(d3);

		Dept d4 = new Dept();
		d4.setDname("Marketing");
		d4.setLoc("HSR");
		em.persist(d4);

		etran.commit();

	}
}
