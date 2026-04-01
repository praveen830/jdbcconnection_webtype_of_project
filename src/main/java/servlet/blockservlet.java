package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dbconnection.fashiondb;
import services.registerservices;
@WebServlet("/block")
public class blockservlet  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("email");
		registerservices s=new registerservices(fashiondb.getcon());
		boolean f=s.blockaccountpage(email);
		if(f) {
			resp.sendRedirect("welcome2.jsp");
		}else {
			resp.sendRedirect("block.jsp");
		}
	}

}
