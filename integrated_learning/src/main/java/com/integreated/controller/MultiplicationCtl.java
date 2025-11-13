package com.integreated.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.integreated.beans.MultiplicationBean;
import com.integrated.model.MultiplicationDao;

/**
 * Servlet implementation class MultiplicationCtl
 */
@WebServlet("/multiplicationServlet")
public class MultiplicationCtl extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MultiplicationCtl() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		

		// Get Parameter mein addition.jsp ka sidhe hm Attribute name denge bs .....
		String data_1 = request.getParameter("firstData_M");

		String data_2 = request.getParameter("secondData_M");
		
		
		// Integer yha mera - Wrapper Class hai.......
		int updatedData_1 = Integer.parseInt(data_1);
		int updatedData_2 = Integer.parseInt(data_2);
		
		int result = updatedData_1 * updatedData_2;
		
	    MultiplicationBean multiplicationBean = new MultiplicationBean();
		multiplicationBean.setMulInput_1(updatedData_1);
		multiplicationBean.setMulInput_2(updatedData_2);
		multiplicationBean.setMulResult(result);
		
		
//		CONSOLE OUTPUT KE LIYE LOGIC HAI 
//		System.out.println("==================================");
//		System.out.println("Front-end Input data 1 is "+additionBean.getAddInput_1());
//		System.out.println("Front-end Input data 2 is "+additionBean.getAddInput_2());
//		System.out.println("Front-end data After Addition Operation "+additionBean.getAddResult());
//		System.out.println("====================================");
		
           long flag = MultiplicationDao.insertMulDetails(multiplicationBean);    // substractionBean Y
           if(flag>0) {
        	   System.out.println("Data got Inserted Sucess --");
        	   response.sendRedirect("resultMultiplication.jsp?msg=success");   //?msg=sucess yha pr Variable 
           }
             else {
            	  response.sendRedirect("errorMultiplication.jsp"); 
           }
		
		
	}

}
