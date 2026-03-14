package com.klu.SKILL_02;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {

	public static void main(String[] args) {

		System.out.println("Hibernate CRUD for Product");

		StandardServiceRegistry ssr = new StandardServiceRegistryBuilder()
				.configure("hibernate.cfg.xml").build();

		Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();

		SessionFactory sf = md.getSessionFactoryBuilder().build();

		Session s = sf.openSession();
		Transaction t = s.beginTransaction();

	/*	// Insert
		Product p1 = new Product();
		p1.setName("Laptop");
		p1.setDescription("HP i7 12th Gen");
		p1.setPrice(98000);
		p1.setQuantity(15);

		s.save(p1);

		Product p2 = new Product();
		p2.setName("Mobile");
		p2.setDescription("Nothing");
		p2.setPrice(40000);
		p2.setQuantity(25);

		s.save(p2);
		System.out.println("Insert Success");
		
		*/

		
		// update
		Product updateProduct = s.get(Product.class, 1);
		if(updateProduct != null) {
			updateProduct.setPrice(70000);
			updateProduct.setQuantity(8);
			s.update(updateProduct);
			System.out.println("Update Success");
		}
//
//		
		// Delete
		Product deleteProduct = s.get(Product.class, 2);
		if(deleteProduct != null) {
			s.delete(deleteProduct);
			System.out.println("Delete Success");
		}

		
		// Display
		List<Product> list = s.createQuery("from Product", Product.class).list();

		for(Product p : list) {
			System.out.println(
					p.getId() + " " +
					p.getName() + " " +
					p.getDescription() + " " +
					p.getPrice() + " " +
					p.getQuantity()
			);
		}

		System.out.println("Display Success");

		t.commit();
		s.close();

		System.out.println("***Success***");
	}
}