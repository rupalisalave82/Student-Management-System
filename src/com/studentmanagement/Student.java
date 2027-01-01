package com.studentmanagement;

public class Student {
	private int id;
	private String name;
	private String course;
	private double marks;
	
	//2. Constructor
	public Student(int id, String name, String course, double marks) {
		this.id= id;
		this.name= name;
		this.course=course;
		this.marks=marks;
				}
	// 3. Getter for ID
	public int getId()
	{
		return id;
	}
	
    //4. Getter for name 
	public String getName()
	{
		return name;
	}
	
	//5. Getter for course
	public String getCourse()
	{
		return course;
	}
	
	//6. Getter for marks
	public double getMarks()
	{
		return marks;
	}
	
	//7. Setter for name 
	public void setName(String name) {
		this.name = name;
	}
	
	//8. Setter for Course
	public void setCourse(String course)
	{
		this.course=course;
	}
	
	//9. Setter for marks 
	public void setMarks(double marks)
	{
		this.marks=marks;
	}
	
	//10. Display Student Details
	@Override
	public String toString()
	{
		return "ID:  " + id + ", Name : " +  name + ", Course : " + course + ", Marks : " + marks; 
	}
}
