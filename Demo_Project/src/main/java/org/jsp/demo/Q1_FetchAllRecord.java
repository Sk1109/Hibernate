package org.jsp.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class Q1_FetchAllRecord {
	public static void main(String[] args) {
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Query<Employee> q = ses.createQuery("select e from Employee e");
		List<Employee> elist = q.getResultList();
		if (elist.size() > 0) {
			for(Employee e : elist) {
				System.out.println(e);
			}
		}
		else {
			System.err.println("No Record Found");
		}

	}
}
