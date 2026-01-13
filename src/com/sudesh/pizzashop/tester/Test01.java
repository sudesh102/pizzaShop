package com.sudesh.pizzashop.tester;

import java.sql.SQLException;
import java.util.Scanner;

import com.sudesh.pizzashop.dao.CustomerDao;
import com.sudesh.pizzashop.entities.Customer;

public class Test01 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Customer customer=new Customer();
		customer.acceptCustomer(sc);
		
		try (CustomerDao customerDao=new CustomerDao()){
			customerDao.insertCustomer(customer);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
