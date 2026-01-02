package com.wipro.food.dao;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.food.bean.FoodOrderBean;
import com.wipro.food.util.DBUtil;

public class FoodOrderDAO {
   public String createRecord(FoodOrderBean bean) {
	   try {
		   Connection con=DBUtil.getDBConnection();
		   PreparedStatement ps=con.prepareStatement("insert into foodorder_tb values(?,?,?,?,?,?,?)");
		   ps.setString(1,bean.getOrderId());
		   ps.setString(2,bean.getCustomerName());
		   ps.setString(3,bean.getFoodItem()); 
		   java.sql.Date sqlDate = new java.sql.Date(bean.getOrderDate().getTime());
		   ps.setDate(4, sqlDate);
		   ps.setInt(5,bean.getQuantity());
		   ps.setDouble(6,bean.getPrice());
		   ps.setString(7,bean.getRemarks());
		   int row=ps.executeUpdate();
		if(row>0)
			  return bean.getOrderId();
		   }
	   catch(Exception e) {
		   System.out.print(e);
	   }
	return "FAILS";
   }
   public FoodOrderBean fetchRecord(String customerName,Date orderDate) {
	   try {
		   Connection con=DBUtil.getDBConnection();
		   PreparedStatement ps=con.prepareStatement("Select * from foodorder_tb where customerName=? and order_date=?");
		   ps.setString(1, customerName);
		   java.sql.Date sqlDate =
				    new java.sql.Date(orderDate.getTime());

				ps.setDate(2, sqlDate);



		   ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			FoodOrderBean bean = new FoodOrderBean();
            bean.setOrderId(rs.getString("ORDERID"));
            bean.setCustomerName(rs.getString("CUSTOMERNAME"));
            bean.setFoodItem(rs.getString("FOODITEM"));
            bean.setOrderDate(rs.getDate("ORDER_DATE"));
            bean.setQuantity(rs.getInt("QUANTITY"));
            bean.setPrice(rs.getDouble("PRICE"));
            bean.setRemarks(rs.getString("REMARKS"));
            return bean;
		}
			   
		   }
	   catch(Exception e) {
		   System.out.print(e);
	   }
	return null;
   }
   public String generateOrderID(String customerName,Date orderDate) {
	   String orderID=null;
	   try {
		   Connection con=DBUtil.getDBConnection();
		   DateFormat f=new SimpleDateFormat("yyyy-MM-dd");
		   String date=f.format(orderDate);
		   PreparedStatement ps=con.prepareStatement("Select foodorder_seq.nextval from dual");
		   ResultSet rs=ps.executeQuery();
		   if(rs.next()) {
			   int seq=rs.getInt(1);
			   orderID=date+customerName.substring(0,2).toUpperCase()+seq;
		   }
		   }
	   catch(Exception e) {
		   System.out.print(e);
	   }
	   return orderID;
	   
   }
   public boolean recordExists(String customerName,Date orderDate) {
	   try {
		   Connection con = DBUtil.getDBConnection();
		   PreparedStatement ps=con.prepareStatement("Select * from foodorder_tb where customername=? and order_date=?");
		   ps.setString(1, customerName);
		   java.sql.Date sqlDate =
				    new java.sql.Date(orderDate.getTime());

				ps.setDate(2, sqlDate);

		   ResultSet rs=ps.executeQuery();
		   if(rs.next()) 
			   return true;
		   }
	   catch(Exception e) {
		   System.out.print(e);
	   }
	   return false;
   }
   public List<FoodOrderBean> fetchAllRecords(){
	   List<FoodOrderBean> beanList=new ArrayList<>(); 
	   try {
		   Connection con = DBUtil.getDBConnection();
		   PreparedStatement ps=con.prepareStatement("Select * from foodorder_tb");
		   ResultSet rs=ps.executeQuery();
		   while(rs.next()) {
			   FoodOrderBean bean=new FoodOrderBean();
			   bean.setOrderId(rs.getString("ORDERID"));
	           bean.setCustomerName(rs.getString("CUSTOMERNAME"));
	           bean.setFoodItem(rs.getString("FOODITEM"));
	           bean.setOrderDate(rs.getDate("ORDER_DATE"));
	           bean.setQuantity(rs.getInt("QUANTITY"));
	           bean.setPrice(rs.getDouble("PRICE"));
	           bean.setRemarks(rs.getString("REMARKS"));
	          beanList.add(bean);			   
		   }
		   }
	   catch(Exception e) {
		   System.out.print(e);
	   }
	   return beanList;
   }
}
