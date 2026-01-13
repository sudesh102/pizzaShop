package com.sudesh.pizzashop.main;

import java.util.Scanner;

import com.sudesh.pizzashop.entities.Customer;

public class SubMenu {

	public static int submenu(Scanner sc,Customer customer) {
		System.out.println("***********************************");
		System.out.println("0.Logout");
		System.out.println("1.Pizza Menu");
		System.out.println("2.Order a Pizza Only enter the id of pizza to place order");
		System.out.println("3.Order History");
		System.out.println("***********************************");
		System.out.println("Enter your choice -");
		return sc.nextInt();
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int choice;
		while((choice=submenu(sc,null))!=0) {
			switch (choice) {
			case 1:
				System.out.println("Pizza menu");
				break;
			case 2:
				System.out.println("Order pizza");
				break;
			case 3:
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
