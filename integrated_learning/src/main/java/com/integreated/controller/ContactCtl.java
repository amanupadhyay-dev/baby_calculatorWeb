package com.integreated.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.integreated.beans.ContactBean;
import com.integrated.model.ContactDao;

/**
 * Servlet implementation class ContactCtl
 */
@WebServlet("/ContactUs")
public class ContactCtl extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ContactCtl() {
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
		
		String name = request.getParameter("user_name");         // Attribute Name - user_name - Html Page se liya hai 
		String email = request.getParameter("user_email");        // Attribute Name
		String phone = request.getParameter("user_phone");
		String topic = request.getParameter("subjectOfQuery");
		String topic_details = request.getParameter("yourProblem");
		
		
		ContactBean contactBean = new ContactBean();
		contactBean.setUserName(name);
		contactBean.setUserEmail(email);
		contactBean.setUserMobileNo(phone);
		contactBean.setQuerySubject(topic);
		contactBean.setQueryDescription(topic_details);
		
		
        long flag = ContactDao.insertIntoContact(contactBean);      // addtionBean Y
        
        
        if(flag>0) {
     	   System.out.println("Data got Inserted Sucess --");
     	   response.sendRedirect("resultContact.jsp?msg=success");   //?msg=sucess yha pr Variable 
        }
          else {
         	  response.sendRedirect("errorContact.jsp"); 
        }
		
		
	}

}
