package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


@WebServlet("/StudentDetails")
public class StudentDetails extends HttpServlet 
{
	String id=null;
	String name=null;
	String item=null;
	//String standard=null;
	ResultSet res=null;
	PreparedStatement pstmt=null;
	Connection con=null;
	String url="jdbc:mysql://localhost:3306/pharmacy";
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
			id=request.getParameter("student_id");//id=002
			pstmt=con.prepareStatement("SELECT * FROM medic WHERE id=?");
			
			pstmt.setString(1, id);
			res=pstmt.executeQuery();
			
			while(res.next()==true)
			{
				id=res.getString(1);
				name=res.getString(2);
				item=res.getString(3);
				//standard=res.getString(4);
				
			}
			PrintWriter pw=response.getWriter();
			pw.println(id+" "+name+" "+item);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
