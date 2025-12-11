package com.anu.model;

import java.sql.Timestamp;

public class User {

	private int user_id;
    private String user_name;
    private String email;
    private String phone_number;
    private String password;
    private String role;
    private String address;
    private Timestamp created_date;
    private Timestamp last_login_date;
    
    public User() {
    }

    public User(int user_id, String user_name, String email, String phone_number,String password, String role, String address,Timestamp created_date,Timestamp last_login_date) {
        this.user_id = user_id;
        this.user_name = user_name;
        this.email = email;
        this.phone_number = phone_number;
        this.password = password;
        this.role = role;
        this.address = address;
        this.created_date = created_date;
        this.last_login_date = last_login_date;
    }

	public User(int user_id, String user_name, String email, String phone_number, String password, String role,
			String address) {
		super();
		this.user_id = user_id;
		this.user_name = user_name;
		this.email = email;
		this.phone_number = phone_number;
		this.password = password;
		this.role = role;
		this.address = address;
	}

	

	public User(String user_name, String email, String phone_number, String password, String role, String address) {
		this.user_name = user_name;
		this.email = email;
		this.phone_number = phone_number;
		this.password = password;
		this.role = role;
		this.address = address;
	}

	public int getUserId() {
		return user_id;
	}

	public void setUserId(int user_id) {
		this.user_id = user_id;
	}

	public String getUserName() {
		return user_name;
	}

	public void setUserName(String user_name) {
		this.user_name = user_name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phone_number;
	}

	public void setPhoneNmumber(String phone_number) {
		this.phone_number = phone_number;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Timestamp getCreatedDate() {
		return created_date;
	}

	public void setCreatedDate(Timestamp created_date) {
		this.created_date = created_date;
	}

	public Timestamp getLastLoginDate() {
		return last_login_date;
	}

	public void setLastLoginDate(Timestamp last_login_date) {
		this.last_login_date = last_login_date;
	}

	@Override
	public String toString() {
		return "User [user_id=" + user_id + ", user_name=" + user_name + ", email=" + email + ", phone_number="
				+ phone_number + ", password=" + password + ", role=" + role + ", address=" + address
				+ ", created_date=" + created_date + ", last_login_date=" + last_login_date + "]";
	}
    
    
	
}
