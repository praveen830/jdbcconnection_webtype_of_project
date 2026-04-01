package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dbconnection.fashiondb;
import models.register;
import services.registerservices;
@WebServlet("/getall")
public class getallservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String tablename=req.getParameter("tablename");
		
		registerservices s= new registerservices(fashiondb.getcon());
		List<register> l=s.totaldetails();
		if(l!=null && !l.isEmpty()) {
			req.setAttribute("table", l);
			req.getRequestDispatcher("display.jsp").forward(req, resp);
			
		}else {
			resp.sendRedirect("getall.jsp");
		}
	}

}
