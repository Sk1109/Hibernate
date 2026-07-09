package org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEmployeeByFetchAndUpdate {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the Employee id");
		int eid = scn.nextInt();
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();
		Employee e = ses.get(Employee.class, eid);
		if (e != null) {
			e.setName("Bharath");
			tran.commit();
		} else {
			System.err.println("No record found since id is incvalid");
		}

	}

}
