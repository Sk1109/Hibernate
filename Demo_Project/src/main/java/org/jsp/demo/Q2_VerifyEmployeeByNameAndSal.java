package org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class Q2_VerifyEmployeeByNameAndSal {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		System.out.println("Enter employee name:");
		String ename = scn.next();
		System.out.println("Enter employee salary:");
		Double sal = scn.nextDouble();
		Query<Employee> q = ses.createQuery("select e from Employee e where e.name=?1 and e.salary=?2");
		q.setParameter(1, ename);
		q.setParameter(2, sal);
		List<Employee> elist = q.getResultList();
		if(elist.size()>0) {
			for(Employee e : elist) {
				System.out.println(e);
			}
		}
		else {
			System.err.println("No Record Found");
		}
	}

}
