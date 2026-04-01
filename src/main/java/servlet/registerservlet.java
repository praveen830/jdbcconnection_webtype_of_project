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
@WebServlet("/register")
public class registerservlet  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=req.getParameter("name");
		String username=req.getParameter("username");
		long mobilenumber=Long.parseLong(req.getParameter("mobilenumber"));
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		register r=new  register(name, username, mobilenumber, email, password);
		registerservices s=new registerservices(fashiondb.getcon());
		boolean f=s.registerpage(r);
		if(f) {
			resp.sendRedirect("login.jsp");
		}else {
			resp.sendRedirect("register.jsp");
		}
	}

}
