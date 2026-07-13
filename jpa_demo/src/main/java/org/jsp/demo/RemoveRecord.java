package org.jsp.demo;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.hibernate.Transaction;

public class RemoveRecord {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction etran = em.getTransaction();
		etran.begin();
		System.out.println("Enter the primary key(i.e DeptNo) to remove:");
		Dept d = em.find(Dept.class, new Scanner(System.in).nextInt());
		if (d != null) {
			em.remove(d);
			etran.commit();
		} else {
			System.out.println("Norecord found, deptNo is invalid");
		}

	}

}
