package nikhil.mini1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class Login extends HttpServlet
{
	Connection con;
	PreparedStatement ps;
	@Override
	public void init(ServletConfig config) throws ServletException
	{
		try
		{
			System.out.print("Hello");
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.print("Hello");
			this.con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","admin");
			this.ps=this.con.prepareStatement("SELECT name,email FROM student WHERE username=? AND password=?");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res)
	{
		String user=req.getParameter("uname");
		String pass=req.getParameter("upass");
		try 
		{
			this.ps.setString(1,user);
			this.ps.setString(2,pass);
			ResultSet x=this.ps.executeQuery();
			try 
			{
				PrintWriter out=res.getWriter();
				if(x.next())
				{
					String name=x.getString(1);
					String email=x.getString(2);
					HttpSession session = req.getSession();
					session.setAttribute("name", name);
					session.setAttribute("username",user);
					session.setAttribute("email",email);
					res.sendRedirect("dashboard.html");
				}
				else
				{
					res.setContentType("text/html");
					out.print("<html>"
							+ "<body align='center'>"
							+ "<h1>Try Again</h1>"
							+ "<form action='login.html'>"
							+ "<input type=submit value=Retry>"
							+ "</body>"
							+ "</html>");
				}
			} 
			catch (IOException e) 
			{
				e.printStackTrace();
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void destroy()
	{
		try
		{
			this.con.close();
			this.ps.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
