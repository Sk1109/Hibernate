package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateRecordUsingSaveOrUpdate {

	public static void main(String[] args) {
		Configuration conf = new Configuration(); //
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();
//		Employee e1 = new Employee(); //
//		e1.setId(3);
//		e1.setName("Anukriti");
//		ses.saveOrUpdate(e1);
		
		Employee e2 = new Employee(); 
		e2.setId(8);				//It will  search for Id but since id is not there it will create one record with this Id
		e2.setName("Anuradha");		// But since we are using generator identity in our datatbase which is auto assigning id's
		e2.setSalary(145000);		// Giving our own id will not work on our table as clash will happen. We need to change the generator as Assigned
		ses.saveOrUpdate(e2);
		
		tran.commit();

	}

}
