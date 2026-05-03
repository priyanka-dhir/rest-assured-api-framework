package com.api.framework.pojo;

public class User {
    private String name;
	private String job;
	
	 // Default constructor (IMPORTANT for Jackson)
	public User() {
	}
	
    // Parameterized constructor (for easy object creation)
    public User(String name, String job) {
        this.name = name;
        this.job = job;
    }
    
    // Getter and Setter
    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getJob() {
		return job;
	}
	public void setJob(String job) {
		this.job = job;
	}
}