package Sys;

import java.util.Comparator;

public class student {
	
	private String name;
	private int age;
	private int id;
	
	student(String name,int age, int id){
		this.name=name;
		this.age=age;
		this.id=id;
	}
	
	public void setAge(int age) {
		this.age=age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setId(int id) {
		this.id=id;
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
		
	}
    public int getAge() {
    	return age;
    }
    
    public void display() {
    	System.out.println("Name :"+name);
    	System.out.println("Age :"+age);
    	System.out.println("Id :"+ id);
    }
}
