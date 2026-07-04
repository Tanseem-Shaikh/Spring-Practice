package com.entity;

public class Department {

	private int deptId;
	private String dept_name;
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Department(int deptId, String dept_name) {
		super();
		this.deptId = deptId;
		this.dept_name = dept_name;
	}
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getDept_name() {
		return dept_name;
	}
	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}
	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", dept_name=" + dept_name + "]";
	}
	
	
	
}
