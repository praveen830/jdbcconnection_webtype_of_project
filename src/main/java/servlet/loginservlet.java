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
@WebServlet("/login")
public class loginservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		register r= new register();
		r.setEmail(email);
		r.setPassword(password);
		registerservices s= new registerservices(fashiondb.getcon());
		boolean f= s.login(r);
		if(f) {
			resp.sendRedirect("welcome.jsp");
		}else {
			resp.sendRedirect("login.jsp");
		}
			}

}
