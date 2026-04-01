package dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class fashiondb {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/fashion";
	private static final String user="root";
	private static final String pass="Root";
	private static  Connection conn=null;
	public static Connection getcon() {
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, user, pass);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}

}
