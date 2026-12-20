package nikhil.mini1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class Edit extends HttpServlet
{
	Connection con;
	PreparedStatement ps;
	@Override
	public void init(ServletConfig config) throws ServletException
	{
		try
		{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			this.con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","admin");
			this.ps = this.con.prepareStatement("UPDATE Student SET username=?, email=? WHERE username=?");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res)
	{
		HttpSession session=req.getSession(false);
		try 
		{
			if(session==null)
			{
				res.sendRedirect("login.html");
				return;
			}
			String oldUser=(String) session.getAttribute("username");
			String user=req.getParameter("uname");
	        String email=req.getParameter("email");
			this.ps.setString(1,user);
			this.ps.setString(2,email);
			this.ps.setString(3,oldUser);
			int x=this.ps.executeUpdate();
			if(x==1)
			{
				session.setAttribute("username",user);
				session.setAttribute("email",email);
				res.sendRedirect("dashboard.html");
			}
			else
			{
				res.getWriter().print("<html>"
						+ "<body align=center>"
						+ "<h3>"
						+ "Profile update failed"
						+ "</h3>"
						+ "</body>"
						+ "</html>");
			}
		} 
		catch (Exception e) 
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
