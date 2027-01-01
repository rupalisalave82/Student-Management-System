package com.studentmanagement;
import java.util.Scanner;

public class Main 
{

	public static void main(String[] args)
	{
		Scanner sc  = new Scanner(System.in);
		
		StudentService service = new StudentService();
		
		int choice;
		do
	{
		System.out.println("\n=======STUDENT MANAGEMENT SYSTEM ===========");
		System.out.println("1. Add Students");
		System.out.println("2. View Students ");
		System.out.println("3. Search Students ");
		System.out.println("4. Update Students ");
		System.out.println("5. Delete Students ");
		System.out.println("6. Exit ");
		
		System.out.print("Enter choice :");
		
	choice = sc.nextInt();
	
	switch (choice)
	{
	case 1:
		System.out.print("Enter ID:  ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter Course :");
		String course = sc.nextLine();
		
		System.out.print("Enter Marks : ");
		double marks = sc.nextDouble();
		
		Student student = new Student(id,name,course, marks);
		service.addstudent(student);
		break;
		
		
	case 2:
		service.viewStudents();
		break;
		
	case 3:
		System.out.print("Enter Student ID : ");
		int searchId = sc.nextInt();
		
		Student result = service.findStudent(searchId);
		
		if(result !=null)
		{
			System.out.println(result);
		}
		else
		{
			System.out.println("Student not found!");
		}
		break;
	
	
	case 4:
		System.out.print("Enter Student ID : ");
		int updateId = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter New Name : ");
		String newName = sc.nextLine();
		
		System.out.print("Enter New Course : ");
		String newCourse = sc.nextLine();
		
		System.out.print("Enter New Marks : " );
		double newMarks = sc.nextDouble();
		
		service.updateStudent(updateId, newName, newCourse, newMarks);
		break;
		
	case 5:
		System.out.print("Enter Student ID: ");
		int deleteId = sc.nextInt();
		  service.deleteStudent(deleteId);
          break;

      case 6:
          System.out.println("Thank you for using Student Management System!");
          break;

      default:
          System.out.println("Invalid Choice!");
  }

} while (choice != 6);

sc.close();
}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		