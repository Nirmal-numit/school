package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


@WebServlet("/student_update")
public class Student_update extends HttpServlet 
{
	String id=null;
	String name=null;
	String address=null;
	String standard=null;
	//String qualification=null;
	
	ResultSet res=null;
	PreparedStatement pstmt=null;
	Connection con=null;
	String url="jdbc:mysql://localhost:3306/school";
	String userid="root";
	String password="system";
	
	public void init()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load success");
		}
		catch(Exception e)
		{
			System.out.println("Driver load failed");
		}
		
		try
		{
			con=DriverManager.getConnection(url,userid,password);
			System.out.println("Connection success");
		}
		catch(Exception e)
		{
			System.out.println("Connection failed");
		}
	}
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try
		{
			
			id=request.getParameter("student_id");
			name=request.getParameter("student_name");
			address=request.getParameter("student_address");
			standard=request.getParameter("student_standard");
			
			pstmt=con.prepareStatement("UPDATE student SET name=?,address=?,standard=? WHERE id=?");
			
			
			
			pstmt.setString(1,name);
			pstmt.setString(2,address);
			pstmt.setString(3,standard);
			pstmt.setString(4,id);
		
			int row=pstmt.executeUpdate();
				
			response.sendRedirect("success.html");
		}
		catch(Exception e)
		{
			response.sendRedirect("fail.html");
		}

	
	}
}
