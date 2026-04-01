package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import models.register;

public class registerservices {
	public Connection conn;
	

	
	public registerservices(Connection conn) {
		super();
		this.conn = conn;
	}
	public boolean registerpage(register r) {
		boolean f=false;
		try {
			String sql="insert into register (name,username,mobilenumber,email,password)values(?,?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, r.getName());
			pmst.setString(2, r.getUsername());
			pmst.setLong(3, r.getMobilenumber());
			pmst.setString(4, r.getEmail());
			pmst.setString(5, r.getPassword());
			int i=pmst.executeUpdate();
			if(i==1) {
				f=true;
			}
			pmst.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
	}
	public boolean blockaccountpage(String email) {
		boolean f=false;
		try {
			String sql="delete from register where email=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, email);
			int i=pmst.executeUpdate();
			if(i==1) {
			f=true;
		
			}
			pmst.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
		
	}
	public boolean forgotpasswordpage(register r,String email) {
		boolean f=false;
		try {
			String sql="update register set password=? where email=? ";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, r.getPassword());
			pmst.setString(2, email);
			int i=pmst.executeUpdate();
			if(i==1) {
				f=true;
			}
			pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	public boolean login(register r) {
		boolean f=false;
		try {
			String sql="select * from register where email=? and password=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, r.getEmail());
			pmst.setString(2, r.getPassword());
			ResultSet rs=pmst.executeQuery();
			if(rs.next()) {
				f=true;
				
			}
			pmst.close();
			rs.close();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
	}
	public List<register> totaldetails(){
		List<register> l=new ArrayList<register>();
		register r=null;
		try {
			String sql="select * from register";
			PreparedStatement pmst=conn.prepareStatement(sql);
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				r=new register();
				r.setName(rs.getString("name"));
				r.setUsername(rs.getString("username"));
				r.setMobilenumber(rs.getLong("mobilenumber"));
				r.setEmail(rs.getString("email"));
				r.setPassword(rs.getString("password"));
				l.add(r);
			}
			pmst.close();
			rs.close();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return l;
	}

}
