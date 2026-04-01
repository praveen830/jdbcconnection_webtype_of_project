package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dbconnection.fashiondb;
import models.register;
import services.registerservices;
@WebServlet("/forgot")
public class forgotservlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String newpassword=req.getParameter("newpassword");
		String conformpassword=req.getParameter("conformpassword");
		if(!newpassword.equals(conformpassword)) {
			resp.sendRedirect("forgot.jsp");
		}
		register r= new register();
		r.setPassword(newpassword);
		r.setEmail(email);
		
		registerservices s=new registerservices(fashiondb.getcon());
		boolean f=s.forgotpasswordpage(r, email);
		if(f) {
			resp.sendRedirect("welcome1.jsp");
		}else {
			resp.sendRedirect("forgot.jsp");
		}
	
		
		// TODO Auto-generated method stub
			}

}
