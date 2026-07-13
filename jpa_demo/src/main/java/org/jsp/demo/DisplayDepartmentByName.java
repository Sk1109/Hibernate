package org.jsp.demo;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayDepartmentByName {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		Query q = em.createQuery("select d from Dept d where d.dname=?1");
		System.out.println("Enter the name to find:");
		q.setParameter(1, new Scanner(System.in).nextLine());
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
