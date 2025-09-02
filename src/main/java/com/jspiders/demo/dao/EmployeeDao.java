package com.jspiders.demo.dao;

import com.jspiders.demo.dto.Employee;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;


public class EmployeeDao {
	
	public static void registerEmployee(int employeeId,String name,String email,String contact) {
		//values are private so can't use obj ref
		Employee employee=new Employee();
		employee.setEmployeeId(employeeId);
		employee.setName(name);
		employee.setEmail(email);
		employee.setContact(contact);
		//connection
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		//transaction(DML Operation)
		EntityTransaction transaction=manager.getTransaction();
		transaction.begin();
		manager.persist(employee);
		transaction.commit();
	}
	
	public static void findEmployee(int employeeId)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
//		DQL Operation no need transaction
		Employee employee = manager.find(Employee.class,employeeId);
		System.out.println(employee);
		if(employee!=null) {
			System.out.println(employee.getEmployeeId());
			System.out.println(employee.getName());
			System.out.println(employee.getContact());
			System.out.println(employee.getEmail());
		}else {
			System.out.println("Invalid Input");
		}
	}
	public static void updateEmployee(int employeeId)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		Employee employee = manager.find(Employee.class,employeeId);
		if(employee!=null)
		{
			employee.setEmail("sriram@gmail.com");
			transaction.begin();
			manager.persist(employee);
			transaction.commit();
			System.out.println("Employee Record Updated Successfully");
		}
		else {
			System.out.println("Invalid EmployeeId");
		}
		
	}
	public static void deleteEmployee(int employeeId)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		Employee employee = manager.find(Employee.class,employeeId);
		if(employee!=null)
		{
			transaction.begin();
			manager.remove(employee);
			transaction.commit();
			System.out.println("Employee Record Deleted Successfully");
		}
		else {
			System.out.println("Invalid EmployeeId");
		}
		
	}
}
//alt shift +s=geter

//ctrl+2
//alt+shift+o//setter and peris for update
//ctrl+alt+s