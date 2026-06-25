package org.jsp.onetooneuni;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SaveRecord {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction etran = em.getTransaction();
		etran.begin();
		Person p = new Person();
		p.setName("Aman");
		p.setPhone(9712509801L);

		Pancard card = new Pancard();
		card.setPanNo("AMANM1234I");
		card.setDob("19-11-1983");

		p.setCard(card);

		em.persist(card);   //cascade all done
		em.persist(p);
		etran.commit();

	}

}
