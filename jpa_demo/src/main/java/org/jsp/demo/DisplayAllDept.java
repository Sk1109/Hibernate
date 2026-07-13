package org.jsp.demo;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayAllDept {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		Query q = em.createNamedQuery("findAll");
		List<Dept> dlist = q.getResultList();
		if(dlist.size()>0) {
			Iterator<Dept> i = dlist.iterator();
			while(i.hasNext()) {
				System.out.println(i.next());
			}
			
		}
		else {
			System.err.println("No Records Found!!");
		}
	}

}
