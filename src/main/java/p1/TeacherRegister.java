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


@WebServlet("/TeacherRegister")
public class TeacherRegister extends HttpServlet 
{
	String id=null;
	String name=null;
	String address=null;
	String department=null;
	String qualification=null;
	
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
			id=request.getParameter("teacher_id");
			name=request.getParameter("teacher_name");
			department=request.getParameter("teacher_department");
			address=request.getParameter("teacher_address");
			qualification=request.getParameter("teacher_qualification");
			
			pstmt=con.prepareStatement("INSERT INTO teacher VALUES(?,?,?,?,?)");
			
			pstmt.setString(1,id);
			pstmt.setString(2,name);
			pstmt.setString(3,address);
			pstmt.setString(4,department);
			pstmt.setString(5,qualification);
			
			int row=pstmt.executeUpdate();
			//System.out.println("Data insert success");
			
			response.sendRedirect("success.html");
		}
		catch(Exception e)
		{
			response.sendRedirect("fail.html");
		}
	}
}
