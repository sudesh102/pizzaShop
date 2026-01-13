package com.sudesh.pizzashop.main;

import com.sudesh.pizzashop.dao.CustomerDao;
import com.sudesh.pizzashop.entities.Customer;
import java.sql.SQLException;
import java.util.Scanner;

public class Mainmenu {
	public static void registerCustomer(Scanner sc) {
		Customer customer=new Customer();
		customer.acceptCustomer(sc);
		try (CustomerDao customerDao=new CustomerDao()){
			customerDao.insertCustomer(customer);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public static Customer logincustomer(Scanner sc) {
		try(CustomerDao customerDao=new CustomerDao()){
			System.out.print("Enter email -");
			String email=sc.next();
			System.out.print("Enter password -");
			String pass=sc.next();
			return customerDao.getCustomer(email,pass);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public static int menu(Scanner sc) {
		System.out.println("******Welcome to Pizza Store*******");
		System.out.println("0.Exit");
		System.out.println("1.Login");
		System.out.println("2.Register");
		System.out.println("***********************************");
		System.out.print("Enter choice -");
		return sc.nextInt();
	}
	public static void main(String[] args) {
		int choice;
		Scanner sc=new Scanner(System.in);
		while((choice=menu(sc))!=0) {
			switch (choice) {
			case 1:
				Customer customer=logincustomer(sc);
				if(customer!=null) {
					SubMenu01.submenu(sc,customer);
				}
				else {
					System.out.println("Invalid usermane / password...");
				}
				break;
			case 2:
				registerCustomer(sc);
				System.out.println("Registered...");
				break;
			default:
				System.out.println("Enter valid choice!!!");
				break;
			}
		}
		System.out.println("Thanks for visiting our shop.... :)");
	}

}
