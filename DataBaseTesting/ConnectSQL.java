package DataBaseTesting;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;




public class ConnectSQL {
	
		
		public static void main(String[] args)  throws ClassNotFoundException, SQLException 
		{
			
		
		
		Class.forName("com.mysql.jdbc.Driver");
		System.out.println("Driver loaded....");
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/demo","root","mysql");
		System.out.println("Connected to DB.....");
		Statement st= con.createStatement();
		ResultSet rs=st.executeQuery("select * from emp_details where age=30");
	     while(rs.next())
	     	{
		
		String names=rs.getString("name");
		String salary=rs.getString("salary");
		
		System.out.println("Names are:"+names);
		System.out.println("Salary is:"+salary);
	     	}

		}
		
	}





