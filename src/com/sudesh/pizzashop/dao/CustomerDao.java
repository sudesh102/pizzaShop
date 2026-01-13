package com.sudesh.pizzashop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.sudesh.pizzashop.entities.Customer;
import com.sudesh.pizzashop.utils.DBUtil;

public class CustomerDao implements AutoCloseable{
		private Connection connection;
		public CustomerDao() throws SQLException{
			connection=DBUtil.getConnection();
		}
		public void insertCustomer(Customer customer) throws SQLException {
			String sql="INSERT INTO customer(name,email,password,mobile) VALUES(?,?,?,?)";
			try(PreparedStatement insertstmt=connection.prepareCall(sql)){
				insertstmt.setString(1, customer.getName());
				insertstmt.setString(2, customer.getEmail());
				insertstmt.setString(3, customer.getPassword());
				insertstmt.setString(4, customer.getMobile());
				
				insertstmt.executeUpdate();
			}
		}
		public Customer getCustomer(String email,String pass) throws SQLException {
			String sql="SELECT * FROM customer WHERE email=? AND password=?";
			
			try(PreparedStatement selectstmt=connection.prepareCall(sql)){
				selectstmt.setString(1, email);
				selectstmt.setString(2, pass);
				ResultSet rs=selectstmt.executeQuery();
				
				if(rs.next()) {
					Customer customer=new Customer();
					
					customer.setCid(rs.getInt(1));
					customer.setName(rs.getString(2));
					customer.setEmail(email);
					customer.setPassword(pass);
					customer.setMobile(rs.getString(5));
					return customer;
				}
			}
			return null;
		}
		@Override
		public void close() throws SQLException {
			if(connection!=null) {
				connection.close();
			}
		}
}
