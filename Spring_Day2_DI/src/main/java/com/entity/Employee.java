package com.entity;

public class Employee {

	private int id;
	private String name;
	private String city;
	private String email;
	private Department dept;
	public Employee() {
		super();
	
	}
	
	public Employee(int id, String name, String city, String email, Department dept) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.email = email;
		this.dept = dept;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", city=" + city + ", email=" + email + ", dept=" + dept + "]";
	}

	
	
}
