package org.jsp.demo;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayByLocation {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		Query q = em.createNativeQuery("select * from dept where loc = ?1", Dept.class);
		System.out.println("Enter Location to find:");
		q.setParameter(1, new Scanner(System.in).next());
		List<Dept> dlist = q.getResultList();
		if (dlist.size() > 0) {
			Iterator<Dept> i = dlist.iterator();
			while (i.hasNext()) {
				System.out.println(i.next());
			}

		} else {
			System.err.println("No Records Found!!");
		}

	}

}
