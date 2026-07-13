package org.jsp.demo;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class FIndDepartment {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		System.out.println("Enter the primary key");
		Dept d = em.find(Dept.class, new Scanner(System.in).nextInt());
		if (d != null) {
			System.out.println(d);
		} else {
			System.out.println("NO recod found!!");
		}
	}

}
