package com.studentmanagement;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class StudentService {

	
	//1. Add student 
	public void addstudent(Student student)
	{
		String sql = "INSERT INTO students (id, name, course, marks) Values (?, ?, ?, ?)";
		
		try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql))
		{
			ps.setInt(1, student.getId());
			ps.setString(2, student.getName());
			ps.setString(3, student.getCourse());
			ps.setDouble(4,student.getMarks());
			
			ps.executeUpdate();
			
			System.out.println("Student added successfully !");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}
	
		//2. View All Students
	public void viewStudents()
	{
		String sql = "SELECT * FROM students";
		
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery())
		{
			while (rs.next())
			{
				Student student = new Student(rs.getInt("id"), rs.getString("name"), rs.getString("course"), rs.getDouble("marks"));
				
				System.out.println(student);
			}
		}
			catch (Exception e )
			{
				e.printStackTrace();
			}
		}
	
	//3. Search Student By ID
		public Student findStudent(int id)
		{
			String sql = "SELECT * FROM students WHERE id = ?";
			
			try(Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql))
			{
				ps.setInt(1, id);
				
				try(ResultSet rs = ps.executeQuery())
				{
					if (rs.next())
					{
						return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("course"), rs.getDouble("marks"));
					}
				}
			}
			catch (Exception e )
			{
				e.printStackTrace();
			}
			return null;
		}
	
		//4. update Student 
		public void updateStudent(int id, String name, String course, double marks)
		{
			String sql = "UPDATE students SET name = ? , course = ? , marks = ? WHERE id = ? ";
			
			try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql))
			{
				ps.setString(1, name);
				ps.setString(2, course);
				ps.setDouble(3, marks);
				ps.setInt(4, id);
			
			int rows = ps.executeUpdate();
			
			if( rows > 0)
			{
				System.out.println("Student updated successfully !");
			}
			else
			{
				System.out.println("Student not found! ");
				
			}			
			}
			catch (Exception e )
			{
				e.printStackTrace();
			}
			
		}
	
		//5. Delete Student 
		public void deleteStudent(int id)
		{
			String sql = "DELETE FROM students WHERE id = ?";
					
					try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql))
					{
						ps.setInt(1, id);
						
						int rows = ps.executeUpdate();
						
						if (rows > 0)
						{
							System.out.println("Student deleted successfully !");
						
						}
						else
						{
							System.out.println("Student not found !");
						}
					}
			catch (Exception e)
			{
				e.printStackTrace();
			}
		}
	
	//6. Get All Students
		public List<Student> getAllStudents()
		{
			List<Student> students = new ArrayList<>();
			
			String sql = "SELECT * FROM students";
			
			try(Connection con = DBConnection.getConnection();PreparedStatement ps= con.prepareStatement(sql);ResultSet rs= ps.executeQuery())
			{
				while (rs.next())
				{
					students.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("course"),rs.getDouble("marks")));
				}
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
			return students;
		}
		
	}
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		