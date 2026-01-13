package com.sudesh.pizzashop.main;

import java.sql.SQLException;
import java.util.Scanner;

import com.sudesh.pizzashop.dao.OrderDao;
import com.sudesh.pizzashop.dao.PizzaDao;
import com.sudesh.pizzashop.entities.Customer;

public class SubMenu01 {
	Scanner sc=new Scanner(System.in);
	
	public static void displayMenu() {
		try (PizzaDao pizzaDao = new PizzaDao()) {
//	        pizzaDao.getAllPizza().forEach(pizza -> {
//	            System.out.printf("ID: %d | Name: %s | Description: %s | Price: %.2f%n",
//	                pizza.getMid(), pizza.getName(), pizza.getDescription(), pizza.getPrice());
//	        });
			pizzaDao.getAllPizza().forEach(p->System.out.println(p));
	    } catch (SQLException e) {
	        System.out.println("Error fetching pizza menu: " + e.getMessage());
	        e.printStackTrace();
	    } catch (Exception e1) {
			e1.printStackTrace();
		}
	}
	public static void orderPizza(Scanner sc,Customer customer) {
		System.out.print("Enter menu id -");
		int mid=sc.nextInt();
		try(OrderDao orderDao=new OrderDao()){
			orderDao.placeorder(mid, customer.getCid());
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public static void displayHistory(Customer customer) {
		try(OrderDao orderDao=new OrderDao()){
			System.out.println("****ORDER HISTORY****");
			orderDao.getAllHistory(customer.getCid()).forEach(p->System.out.println(p));
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static int menu(Scanner sc) {
		System.out.println("\n***********************************\n");
		System.out.println("0.Logout");
		System.out.println("1.Pizza Menu");
		System.out.println("2.Order a Pizza Only enter the id of pizza to place order");
		System.out.println("3.Order History");
		System.out.println("***********************************");
		System.out.print("Enter your choice -");
		return sc.nextInt();
	}
	public static void submenu(Scanner sc, Customer customer) {
		
		int choice;
		System.out.println("Welcome -"+customer.getName());
		while((choice=menu(sc))!=0) {
			switch (choice) {
			case 1:
				System.out.println("Pizza menu");
				displayMenu();
				break;
			case 2:
				orderPizza(sc,customer);
				System.out.println("Order pizza");
				break;
			case 3:
				displayHistory(customer);
				System.out.println("History");
				break;

			default:
				System.out.println("Enter valid choice!!!");
				break;
			}
		}
		System.out.println("Logged out...");
	}

}
