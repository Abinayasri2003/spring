package com.jspiders.demo.dao;

import com.jspiders.demo.dto.Product;
import com.jspiders.demo.dto.Product;

import  javax.persistence.EntityManager;
import  javax.persistence.EntityManagerFactory;
import  javax.persistence.EntityTransaction;
import  javax.persistence.Persistence;

public class ProductDao {
	public static void productDetails(int productId,String brand,String price) {
		Product pro=new Product();
		pro.setProductId(productId);
		pro.setBrand(brand);
		pro.setPrice(price);
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		//transaction
		EntityTransaction transaction=manager.getTransaction();
		transaction.begin();
		manager.persist(pro);
		transaction.commit();
	}
		
		public static void findProduct(int productId)
		{
			EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
			EntityManager manager = factory.createEntityManager();
//			DQL Operation no need transaction
			Product product = manager.find(Product.class,productId);
			System.out.println(product);
			if(product!=null) {
				System.out.println(product.getProductId());
				System.out.println(product.getBrand());
				System.out.println(product.getPrice());
			}else {
				System.out.println("Invalid Input");
			}
		}
		public static void updateProduct(int ProductId)
		{
			EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
			EntityManager manager = factory.createEntityManager();
			EntityTransaction transaction = manager.getTransaction();
			Product product = manager.find(Product.class,ProductId);
			if(product!=null)
			{
				product.setPrice("450");
				transaction.begin();
				manager.persist(product);
				transaction.commit();
				System.out.println("Product Record Updated Successfully");
			}
			else {
				System.out.println("Invalid ProductId");
			}
		}
		public static void findPro(int productId)
		{
			EntityManagerFactory factory=Persistence.createEntityManagerFactory("development");
			EntityManager manager1 = factory.createEntityManager();
			EntityManager manager2 = factory.createEntityManager();


			Product product1 = manager1.find(Product.class,productId);
			Product product2 = manager1.find(Product.class,productId);
			Product product3 = manager1.find(Product.class,productId);
			Product product4 = manager2.find(Product.class,productId);
		}
			
}
