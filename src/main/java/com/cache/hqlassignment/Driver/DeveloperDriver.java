package com.cache.hqlassignment.Driver;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.cache.hqlassignment.Entity.Developer;

public class DeveloperDriver {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		EntityManager em = Persistence.createEntityManagerFactory("pg").createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		System.out.println("------------.-------------WELCOME TO PROFILE PORTAL----------------.-------------------");
		
		for( ; ;)
		{
			System.out.println("1. Insert new developer data");
			System.out.println("2. Update developer name by id");
			System.out.println("3. Update developer gender by id");
			System.out.println("4. Update developer salary by id");
			System.out.println("5. Update developer name and gender by id");
			System.out.println("6. Delete all developer data");
			System.out.println("7. Delete one developer data");
			System.out.println("8. Display all developer data");
			System.out.println("9. Display one developer data");
			System.out.println("10. Exit");
			
			System.out.println("Enter the number: ");
			int ip = sc.nextInt();
			
			switch(ip)
			{
				case 1:
					System.out.println("Insert new developer data");
					Developer d = new Developer();
					System.out.println("Enter the id: ");
					int id = sc.nextInt();
					d.setId(id);
					System.out.println("Enter the name: ");
					String name = sc.next();
					d.setName(name);
					System.out.println("Enter the salary: ");
					double sal = sc.nextDouble();
					d.setSalary(sal);
					System.out.println("Enter the gender: ");
					String gender = sc.next();
					d.setGender(gender);
					sc.nextLine();
					System.out.println("Enter the skill: ");
					String skill = sc.next();
					d.setSkill(skill);
					
					et.begin();
					em.persist(d);
					et.commit();
					System.out.println("Data inserted successfully");
					break;
					
				case 2:
					System.out.println("Update developer name by id");
					et.begin();
					Query query = em.createQuery("UPDATE Developer d set d.name = ?1 WHERE d.id = ?2");
					System.out.println("Enter id to update developer name: ");
					int updated = sc.nextInt();
					query.setParameter(2, updated);
					System.out.println("Enter the updated developer name: ");
					String updName = sc.next();
					query.setParameter(1, updName);
					query.executeUpdate();
					et.commit();
					System.out.println("Update the data successfully");
					break;
					
				case 3:
					System.out.println("Update developer gender by id");
					et.begin();
					Query query2 = em.createQuery("UPDATE Developer d set d.gender = ?1 WHERE d.id = ?2");
					System.out.println("Enter id to update developer gender: ");
					int updated1 = sc.nextInt();
					query2.setParameter(2, updated1);
					System.out.println("Enter the updated developer gender: ");
					String upGender = sc.next();
					query2.setParameter(1, upGender);
					query2.executeUpdate();
					et.commit();
					System.out.println("Update the data successfully");
					break;
					
				case 4:
					System.out.println("Update developer salary by id");
					et.begin();
					Query query3 = em.createQuery("UPDATE Developer d set d.salary = ?1 WHERE d.id = ?2");
					System.out.println("Enter id to update developer salary: ");
					int updated3 = sc.nextInt();
					query3.setParameter(2, updated3);
					System.out.println("Enter the updated developer salary: ");
					double upSalary = sc.nextDouble();
					query3.setParameter(1, upSalary);
					query3.executeUpdate();
					et.commit();
					System.out.println("Update the data successfully");
					break;
					
				case 5:
					System.out.println("Update developer name and gender by id");
					et.begin();
					Query query4 = em.createQuery("UPDATE Developer d set d.name = :name, d.gender = :gender WHERE d.id = :id");
					System.out.println("Enter id to update developer name & gender: ");
					int updated4 = sc.nextInt();
					query4.setParameter("id", updated4);
					System.out.println("Enter the updated developer name: ");
					String upName = sc.next();
					query4.setParameter("name", upName);
					System.out.println("Enter the updated developer gender: ");
					String updGender = sc.next();
					query4.setParameter("gender", updGender);
					query4.executeUpdate();
					et.commit();
					System.out.println("Update the data successfully");
					break;
				
				case 6:
					System.out.println("Delete all developer data");
					System.out.println("Are you sure you want to delete all developer data?");
					String userIP = sc.next();
					if(userIP.equalsIgnoreCase("yes"))
					{
						et.begin();
						Query query5 = em.createQuery("DELETE from Developer");
						int rows = query5.executeUpdate();
						et.commit();
						System.out.println("All "+rows+"developer data deleted successfully");
					}
					break;
					
				case 7:
					System.out.println("Delete one developer data");
					et.begin();
					Query query6 = em.createQuery("DELETE from Developer d where d.id=?1");
					System.out.println("Enter id to delete developer: ");
					int deleted = sc.nextInt();
					query6.setParameter(1, deleted);
					query6.executeUpdate();
					et.commit();
					System.out.println("Data deleted successfully");
					break;
				
				case 8:
					System.out.println("Display all developer data");
					Query query7 = em.createQuery("from Developer");
					List<Developer> list = query7.getResultList();
//					System.out.println(list);
					list.forEach(System.out::println);
					System.out.println("All developer data fetch successfully");
					break;
					
				case 9:
					System.out.println("Display one developer data");
					Query query8 = em.createQuery("from Developer d where d.id =?1 ");
					System.out.println("Enter id to show develpoer data: ");
					int fetch = sc.nextInt();
					query8.setParameter(1, fetch);
					Developer developer = (Developer) query8.getSingleResult();
					System.out.println(developer);
					System.out.println("Display the record successfully");
					break;
					
				case 10:
					System.out.println("Do you want to exit?");
					String s = sc.next();
					if(s.equalsIgnoreCase("yes"))
					{
						System.out.println("Thank You For Use this Portal");
//						sc.close();
//						em.close();
						System.exit(0); 
					}
					break;
					
				default:
					System.out.println("No such data is present");
			}
			
		}
		
	}
}
