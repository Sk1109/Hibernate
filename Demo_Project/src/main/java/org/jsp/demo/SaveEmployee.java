package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveEmployee {

	public static void main(String[] args) {
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();
//		Employee e = new Employee();
//		e.setName("Soumya]");
//		e.setSalary(150000);
//		ses.save(e);					//This is not saved in db as we didnt commit in this. 

		Employee e1 = new Employee();
		e1.setName("Sourabh");
		e1.setSalary(200000);
		ses.save(e1);

		Employee e2 = new Employee();
		e2.setName("Aman");
		e2.setSalary(160000);
		ses.save(e2);
		tran.commit();

	}

}
