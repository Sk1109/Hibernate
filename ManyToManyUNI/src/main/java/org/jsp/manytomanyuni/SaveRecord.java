package org.jsp.manytomanyuni;

import java.util.Arrays;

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

		Batch b1 = new Batch();
		b1.setBatchCode("JFF-HDD-A15");
		b1.setSubject("Hibernate");
		b1.setTrainer("GuruRaj");

		Student s1 = new Student();
		s1.setName("Akshay");
		s1.setPhone(997236719);
		s1.setPerc(78.20);

		Student s2 = new Student();
		s2.setName("DinBandhu");
		s2.setPhone(887236719);
		s2.setPerc(68.20);

		Student s3 = new Student();
		s3.setName("Shejal");
		s3.setPhone(777236719);
		s3.setPerc(98.30);

		Student s4 = new Student();
		s4.setName("Anjali");
		s4.setPhone(667236719);
		s4.setPerc(98.50);

		Student s5 = new Student();
		s5.setName("Mayank");
		s5.setPhone(557236719);
		s5.setPerc(84.50);

		b1.setStudents(Arrays.asList(s2, s4, s5));

		Batch b2 = new Batch();
		b2.setBatchCode("JFF-SPP-A17");
		b2.setSubject("Spring");
		b2.setTrainer("Anugraha");
		b2.setStudents(Arrays.asList(s1, s2, s4, s5));

		Batch b3 = new Batch();
		b3.setBatchCode("JFF-JVV-A19");
		b3.setSubject("JAVA");
		b3.setTrainer("Keshava");
		b3.setStudents(Arrays.asList(s1, s2, s3, s4, s5));
		
		

	}

}
