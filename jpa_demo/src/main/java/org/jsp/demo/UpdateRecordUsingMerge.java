package org.jsp.demo;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecordUsingMerge {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction etran = em.getTransaction();
		etran.begin();
		Dept d = new Dept();
		d.setDeptno(5);
		d.setDname("Accounts");
		d.setLoc("BTM");
		em.merge(d);

		Dept d1 = new Dept();
		d1.setDeptno(10);
		d1.setDname("Marketing");
		d1.setLoc("HSR");
		em.merge(d1);
		
		etran.commit();
	}

}
