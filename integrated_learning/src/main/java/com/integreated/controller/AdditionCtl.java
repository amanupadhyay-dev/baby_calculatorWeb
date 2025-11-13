package com.integreated.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.integreated.beans.AdditionBean;
import com.integrated.model.AdditionDao;

/**
 * Servlet implementation class AdditionCtl
 */
@WebServlet("/additionServlet")
public class AdditionCtl extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdditionCtl() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Controller is getting call - Inside the Get Method");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
     
		// Get Parameter mein addition.jsp ka sidhe hm Attribute name denge bs .....
		String data_1 = request.getParameter("firstData");

		String data_2 = request.getParameter("secondData");
		
		
		// Integer yha mera - Wrapper Class hai.......
		int updatedData_1 = Integer.parseInt(data_1);
		int updatedData_2 = Integer.parseInt(data_2);
		
		int result = updatedData_1 + updatedData_2;
		
		AdditionBean additionBean = new AdditionBean();
		additionBean.setAddInput_1(updatedData_1);
		additionBean.setAddInput_2(updatedData_2);
		additionBean.setAddResult(result);
		
//		CONSOLE OUTPUT KE LIYE LOGIC HAI 
//		System.out.println("==================================");
//		System.out.println("Front-end Input data 1 is "+additionBean.getAddInput_1());
//		System.out.println("Front-end Input data 2 is "+additionBean.getAddInput_2());
//		System.out.println("Front-end data After Addition Operation "+additionBean.getAddResult());
//		System.out.println("====================================");
		
           long flag = AdditionDao.insertAddDetails(additionBean);    // addtionBean Y
           if(flag>0) {
        	   System.out.println("Data got Inserted Sucess --");
        	   response.sendRedirect("resultAddition.jsp?msg=success");   //?msg=sucess yha pr Variable 
           }
             else {
            	  response.sendRedirect("errorAddition.jsp"); 
           }
		
		
	
	}

}
