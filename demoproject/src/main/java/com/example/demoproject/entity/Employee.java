package com.example.demoproject.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	
	private int id;
	private String height;
	private String weight;
	
	
	
//	just to check
    private int total;
    private double average;
    private double percentage;
    private String result;
    
    public Employee() {
		// TODO Auto-generated constructor stub
	}
    
    

	public Employee(int id, String height, String weight) {
		super();
		this.id = id;
		this.height = height;
		this.weight = weight;
	}



	public Employee(int id, String height, String weight, int total, double average, double percentage, String result) {
		super();
		this.id = id;
		this.height = height;
		this.weight = weight;
		this.total = total;
		this.average = average;
		this.percentage = percentage;
		this.result = result;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public double getAverage() {
		return average;
	}

	public void setAverage(double average) {
		this.average = average;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}
    
    
	
}

