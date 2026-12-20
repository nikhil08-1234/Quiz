package nikhil.mini1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class Register extends HttpServlet
{
	Connection con;
	PreparedStatement ps1;
	PreparedStatement ps2;
	@Override
	public void init(ServletConfig config) throws ServletException
	{
		try
		{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			this.con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","admin");
			this.ps1=this.con.prepareStatement("INSERT INTO Student VALUES(?,?,?,?,?)");
			this.ps2=this.con.prepareStatement("SELECT user FROM Student WHERE name=? AND email=?");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res)
	{
		String fullname = req.getParameter("rname");
		String email = req.getParameter("remail");
		String user = req.getParameter("runame");
		String password = req.getParameter("rpass");
		String cpassword = req.getParameter("rcpass");
		String img="img_1";
		if (password.equals(cpassword))
		{
			try 
			{
				this.ps2.setString(1,fullname);
				this.ps2.setString(2,email);
				ResultSet x1=this.ps2.executeQuery();
				if(x1.next())
				{
					PrintWriter out1=res.getWriter();
					res.setContentType("text/html");
					out1.print("<html>"
							+ "<body align='center'>"
							+ "<h1>Already Exist</h1>"
							+ "<form action='register.html'>"
							+ "<input type=submit value=Retry>"
							+ "</body>"
							+ "</html>");
				}
				else
				{
					this.ps1.setString(1,fullname);
					this.ps1.setString(2,email);
					this.ps1.setString(3,user);
					this.ps1.setString(4,password);
					this.ps1.setString(5,img);
					this.ps1.executeUpdate();
					res.sendRedirect("login.html");
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		else
		{
			try 
			{
				PrintWriter out=res.getWriter();
				res.setContentType("text/html");
				out.print("<html>"
						+ "<body align='center'>"
						+ "<h1>Try Again</h1>"
						+ "<form action='register.html'>"
						+ "<input type=submit value=Retry>"
						+ "</form>"
						+ "</body>"
						+ "</html>");
				
			} 
			catch (IOException e) 
			{
				e.printStackTrace();
			}
			
		}
	}
	
	@Override
	public void destroy()
	{
		try
		{
			this.con.close();
			this.ps1.close();
			this.ps2.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
