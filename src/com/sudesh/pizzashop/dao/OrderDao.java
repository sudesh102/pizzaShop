package com.sudesh.pizzashop.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.sudesh.pizzashop.entities.Pizza;
import com.sudesh.pizzashop.utils.DBUtil;

public class OrderDao implements AutoCloseable{
	private Connection connection;
	public OrderDao() throws SQLException{
		connection=DBUtil.getConnection();
	}
	public void placeorder(int mid,int cid) throws SQLException {
		String sql="INSERT INTO orders(cid,mid) VALUES(?,?)";
		try(PreparedStatement insertstmt=connection.prepareCall(sql)){
			insertstmt.setInt(1,cid);
			insertstmt.setInt(2,mid);
			
			insertstmt.executeUpdate();
		}
	}
	public List<Pizza> getAllHistory(int mid) throws SQLException {
		String sql="SELECT m.* FROM menu m INNER JOIN orders o ON m.mid=o.mid WHERE o.cid=?";
		List<Pizza> pizzaList=new ArrayList<Pizza>();
		try(PreparedStatement selectstmt=connection.prepareCall(sql)){
			selectstmt.setInt(1, mid);
			
			ResultSet rs=selectstmt.executeQuery();
			while(rs.next()) {
				Pizza pizza=new Pizza();
				pizza.setMid(rs.getInt(1));
				pizza.setName(rs.getString(2));
				pizza.setDescription(rs.getString(3)); 
				pizza.setPrice(rs.getDouble(4));
				
				pizzaList.add(pizza);
			}
		}
		return pizzaList;
	}
	@Override
	public void close() throws Exception {
		if(connection!=null) {
			connection.close();
		}
	}
	
	
}
