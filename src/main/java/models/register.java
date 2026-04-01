package models;

public class register {
	private String name;
	private String username;
	private long  mobilenumber;
	private String email;
	private String password;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public register(String name, String username, long mobilenumber, String email, String password) {
		super();
		this.name = name;
		this.username = username;
		this.mobilenumber = mobilenumber;
		this.email = email;
		this.password = password;
	}
	public register() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
