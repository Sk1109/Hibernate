package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteRecord {

	public static void main(String[] args) {

		Configuration conf = new Configuration(); //
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();
		Employee e1 = ses.get(Employee.class, 9);
			if(e1!=null) {
				ses.delete(e1);
				tran.commit();
			}
			else {
				System.err.println("Record not found to delete");
			
		}

	}

}
