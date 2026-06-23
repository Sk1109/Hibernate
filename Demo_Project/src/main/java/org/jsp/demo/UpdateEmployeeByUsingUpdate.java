package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEmployeeByUsingUpdate {
public static void main(String[] args) {
	Configuration conf = new Configuration(); //
	conf.configure();
	SessionFactory sef = conf.buildSessionFactory();
	Session ses = sef.openSession();
	Transaction tran = ses.getTransaction();
	tran.begin();
//	Employee e1 = new Employee();
//	e1.setId(1);			//This cannot be  changed as it is PK, infact it is actually searching with this.
//	e1.setName("Bharath");  // But since now when it will search for id 1, there is nothing in database and 
//	e1.setSalary(98000);	// hence it will give exception which is:
//	ses.update(e1);			//OptimisticLockException  
//	tran.commit();
	
	Employee e2 = new Employee();
	e2.setId(2);			//This cannot be  changed as it is PK, infact it is actually searching with this.
	e2.setSalary(78000);	
	ses.update(e2);			// This will set name as null because we did not update all the data members. 
	tran.commit();
}
}

// So to use update we should give all data members. Otherwise it will set the default value.
