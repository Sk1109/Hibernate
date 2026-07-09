package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchEmployeeByLoad {

	public static void main(String[] args) {
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Employee e1 = ses.load(Employee.class, 2);
//		Employee e2 = ses.load(Employee.class, 1); 
//		System.out.println(e2.getName()); // ObjectNotFoundException
		System.out.println(e1.getId());
		System.out.println(e1.getName());
	}

}
