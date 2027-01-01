package com.studentmanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class StudentFileManager
{
	//CSV file name
	private static final String FILE = "students.csv";
	
	// Save student data to CSV file 
	public static void saveStudents(List<Student> students)
	{
		try (BufferedWriter writer = new BufferedWriter (new FileWriter(FILE)))
		{
			//Loop through all students 
			for(Student s : students )
			{
				//Write student details 
				writer.write(s.getId()+ "," + s.getName()+ "," + s.getCourse() + "," + s.getMarks());
				writer.newLine();
			}
			System.out.println("Data saved successfully!");
		}
		catch (IOException e )
		{
			System.out.println("File error:  " + e.getMessage());
		}
	}

	 
	//2. Load Students from CVS File
	public static void loadStudents(StudentService service)
	{
		File file = new File(FILE);
		
		
		
		//Check whether file exists
		if (!file.exists())
		{
			return;
			
		}
		try (BufferedReader reader = new BufferedReader(new FileReader(file)))
		{
			String line;
			
			
			//Read file line by line
			while ((line = reader.readLine()) !=null)
			{
				String[] data = line.split("," , -1);
				
				
				//Check CSV data format
				if (data.length !=4 )
				{
					System.out.println("Invalid student data !");
					continue;
				}
				
				Student student = new Student(Integer.parseInt(data[0]),data[1],data[2],Double.parseDouble(data[3]));
				service.addstudent(student);
			}
			System.out.println("Student data loaded successfully !");
		}
		catch (IOException | IllegalArgumentException e )
		{
			System.out.println("Loading error : " + e.getMessage());
		}
	}

}
