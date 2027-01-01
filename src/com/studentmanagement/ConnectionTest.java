package com.studentmanagement;

import java.sql.Connection;

public class ConnectionTest {

	public static void main(String[] args)
	{
	
		Connection con = DBConnection.getConnection();
		
		if(con != null)
		{
			System.out.println("Connection Test Successful!");
			
			try
			{
				con.close();
			}
			catch (Exception e )
			{
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("Connection Test Failed !");
		}
	}

}
