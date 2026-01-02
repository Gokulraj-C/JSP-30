package com.wipro.food.servlets;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.food.bean.FoodOrderBean;
import com.wipro.food.service.Administrator;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	Administrator admin =new Administrator();
   public String addRecord(HttpServletRequest request) {
	   try {
		   FoodOrderBean bean=new FoodOrderBean();
		   bean.setCustomerName(request.getParameter("customerName"));
		   bean.setFoodItem(request.getParameter("foodItem"));
		   DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		   java.util.Date utilDate = df.parse(request.getParameter("orderDate"));
		   java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

		   bean.setOrderDate(sqlDate);

		   bean.setQuantity(Integer.parseInt(request.getParameter("quantity")));
		   bean.setPrice(Double.parseDouble(request.getParameter("price")));
		   bean.setRemarks(request.getParameter("remarks"));
		   return admin.addRecord(bean);
	   }
	   catch(Exception e) {
		   return "Fail";
	   }
	
   }
   public FoodOrderBean viewRecord(HttpServletRequest request) {
	   try {
		 String customerName=request.getParameter("customerName");
		 DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		 java.util.Date utilDate = df.parse(request.getParameter("orderDate"));
		 java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

		 return admin.viewRecord(customerName, sqlDate);

	   }
	   catch(Exception e) {
		   return null;   
	   }
   }
   public List<FoodOrderBean> viewAllRecords(HttpServletRequest request){
	   return admin.viewAllRecords();
   }
   	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String operation=request.getParameter("operation");
		if("newRecord".equals(operation))
		{
			String result=addRecord(request);
			if(result==null||"Fail".equals(result)) {
				response.sendRedirect("error.html");
			}
			else
				response.sendRedirect("success.html");
		}
		else if("viewRecord".equals(operation)) {
			FoodOrderBean bean=viewRecord(request);
			if(bean==null) {
				request.setAttribute("message","No matching reords exists! Please try again!");
				
			}else {
				request.setAttribute("foodOrder",bean);
				
			}
			RequestDispatcher rd=request.getRequestDispatcher("displayFoodOrder.jsp");
			rd.forward(request, response);
		}
		else if("viewAllRecords".equals(operation)) {
			List<FoodOrderBean> list=viewAllRecords(request);
			if(list==null)
				request.setAttribute("message","No records Available!");
			else 
				request.setAttribute("orderList",list);
			RequestDispatcher rd=request.getRequestDispatcher("displayAllFoodOrders.jsp");
			rd.forward(request, response);
		}
	}

}
