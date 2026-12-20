package nikhil.mini1;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@SuppressWarnings("serial")
public class AvailableExams extends HttpServlet 
{	
	Connection con;
	PreparedStatement ps;
	@Override
	public void init(ServletConfig config)
	{
		try 
		{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			this.con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","admin");
			this.ps=this.con.prepareStatement("Select * from exam");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	public void doGet(HttpServletRequest req,HttpServletResponse res)
	{
		try 
		{
			HttpSession session = req.getSession(false);

			String name = "";

			if(session != null)
			{
			    name = (String)session.getAttribute("name");
			}
			PrintWriter out=res.getWriter();
			res.setContentType("text/html;charset=UTF-8");
			out.print("<!DOCTYPE html>\r\n"
					+ "<html>\r\n"
					+ "<head>\r\n"
					+ "    <meta charset=\"UTF-8\">\r\n"
					+ "    <title>Dashboard</title>\r\n"
					+ "    <style>\r\n"
					+ "        .s1\r\n"
					+ "        {\r\n"
					+ "            background-color:rgb(255, 247, 0);\r\n"
					+ "            height: 60px;\r\n"
					+ "            text-align: center;\r\n"
					+ "            border-radius: 10px;\r\n"
					+ "            padding-top: 15px;\r\n"
					+ "            \r\n"
					+ "        }\r\n"
					+ "        .s11\r\n"
					+ "        {\r\n"
					+ "            font-size: xx-large;\r\n"
					+ "            font-weight: bolder;\r\n"
					+ "            word-spacing: 19px;\r\n"
					+ "            letter-spacing: 8px;\r\n"
					+ "            cursor:default;\r\n"
					+ "        }\r\n"
					+ "        .s2\r\n"
					+ "        {\r\n"
					+ "            position: absolute;\r\n"
					+ "            right: 15px;\r\n"
					+ "            top: 40px;\r\n"
					+ "        }\r\n"
					+ "        .s3\r\n"
					+ "        {\r\n"
					+ "            position: absolute;\r\n"
					+ "            left:8px;\r\n"
					+ "            top: 30px;\r\n"
					+ "            font-weight: bold;\r\n"
					+ "            font-size: larger;\r\n"
					+ "            display: inline-block;\r\n"
					+ "            cursor: pointer;\r\n"
					+ "        }\r\n"
					+ "        .drop\r\n"
					+ "        {\r\n"
					+ "            display: none;\r\n"
					+ "            position: absolute;\r\n"
					+ "            background-color: yellow;\r\n"
					+ "            min-width: 150px;\r\n"
					+ "        }\r\n"
					+ "        .drop a \r\n"
					+ "        {\r\n"
					+ "            display: block;\r\n"
					+ "            padding: 10px;\r\n"
					+ "            text-decoration: none;\r\n"
					+ "            color: black;\r\n"
					+ "            opacity: 0.5;\r\n"
					+ "            transition: 0.3s;\r\n"
					+ "        }\r\n"
					+ "        .s3:hover .drop\r\n"
					+ "        {\r\n"
					+ "            display: block;\r\n"
					+ "        }\r\n"
					+ "        .drop a:hover\r\n"
					+ "        {\r\n"
					+ "            opacity: 1;\r\n"
					+ "        }\r\n"
					+ "        .exam\r\n"
					+ "        {\r\n"
					+ "            background-color: beige;\r\n"
					+ "            height: 250px;\r\n"
					+ "            width: 450px;\r\n"
					+ "            border-radius: 10px;\r\n"
					+ "            font-weight: bolder;\r\n"
					+ "            font-size: larger;\r\n"
					+ " 		   margin-left: 30px;\r\n"
					+ "        }\r\n"
					+ "        .exam-container\r\n"
					+ "        {\r\n"
					+ "            display: flex;\r\n"
					+ "            flex-wrap: wrap;\r\n"
					+ "            gap: 20px;\r\n"
					+ "            align-items: flex-start;\r\n"
					+ "        }\r\n"
					+ "    </style>\r\n"
					+ "</head>\r\n"
					+ "<body bgcolor=\"rgb(177, 245, 7)\">\r\n"
					+ "    <div class=\"s1\">\r\n"
					+ "        <div>\r\n"
					+ "            <div class=\"s3\">Dashboard\r\n"
					+ "                <div class=\"drop\">\r\n"
					+ "                    <br/><br/>\r\n"
					+ "                    <a href=\"\">Available Exams</a><br/><br/>\r\n"
					+ "                    <hr style=\"height: 2px; background-color: red; border: none;\">\r\n"
					+ "                    <br/>\r\n"
					+ "                    <a href=\"\">Exam History</a><br/><br/>\r\n"
					+ "                    <hr style=\"height: 2px; background-color: red; border: none;\">\r\n"
					+ "                    <br/><br/>\r\n"
					+ "                    <a href=\"\">My Results</a><br/><br/>\r\n"
					+ "                    <hr style=\"height: 2px; background-color: red; border: none;\">\r\n"
					+ "                    <br/><br/>\r\n"
					+ "                    <a href=\"dashboard.html\">My Profile</a><br/>\r\n"
					+ "                    <hr style=\"height: 2px; background-color: red; border: none;\">\r\n"
					+ "                    <br/><br/>\r\n"
					+ "                    <a href=\"login.html\" style=\"width: 200px;height: 38px;\">Logout</a><br/>\r\n"
					+ "                </div>\r\n"
					+ "            </div>\r\n"
					+ "            <font class=\"s11\"><font color=\"darkblue\">SRI</font> <font color=\"sky-blue\">PARAYANA</font> <font color=\"blue\">QUIZ</font></font>\r\n"
					+ "        </div>\r\n"
					+ "        <div class=\"s2\">\r\n"
					+ "            <div style=\"position: absolute; bottom: 2px; right: 110px;font-size: larger; font-weight: bolder;color: blueviolet;font-family: Arial, Helvetica, sans-serif;white-space: nowrap;\">Hello "+name+"</div>\r\n"
					+ "            <a href=\"login.html\" style=\"text-decoration: none;background-color: black;font-family: 'Times New Roman', Times, serif;color: red;font-size: large;font-weight: bolder;border-radius: 5px;\">Logout</a>\r\n"
					+ "        </div>\r\n"
					+ "    </div>\r\n"
					+ "    <br/>\r\n"
					+ "    <ins style=\"color: aliceblue;\"><div align=\"center\" style=\"font-weight: bolder;font-size: 30px;font-family: Arial, Helvetica, sans-serif;color: aliceblue;\">Available Exams</div></ins>\r\n"
					+ "    <br/>\r\n"
					+ "<div class=\"exam-container\">\r\n");
			ResultSet rs=this.ps.executeQuery();
			while(rs.next())
			{
				out.print("        <div class=\"exam\">\r\n"
						+ "            <br/>\r\n"
						+ "            <div style=\"text-align: center;\">"+rs.getString(2)+"</div><br/>\r\n"
						+ "            <font style=\"padding-left: 10px;\">Subject:</font><font name=\"sub\" id=\"sub\" style=\"padding-left: 5px;\">"+rs.getString(3)+"</font>\r\n"
						+ "            <br/><br/>\r\n"
						+ "            <font style=\"padding-left: 10px;\">Duration:</font><font name=\"dur\" id=\"dur\" style=\"padding-left: 5px;\">"+rs.getInt(4)+"</font><font style=\"padding-left: 5px;\">Minutes</font>\r\n"
						+ "            <br/><br/>\r\n"
						+ "            <font style=\"padding-left: 10px;\">Total Marks:</font><font name=\"tmarks\" id=\"tmarks\" style=\"padding-left: 5px;\">"+rs.getInt(5)+"</font>\r\n"
						+ "            <br/><br/>\r\n"
						+ "            <div style=\"text-align: center;\">\r\n"
						+ "				<form action='./startExam' method='get'>\r\n"
						+ "						<input type='hidden' name='examId' value='"+rs.getInt(1)+"' /> \r\n"
						+ "						<input type='submit' value='start' style='border:5px solid green;background-color:beige;cursor:pointer;font-size:large;font-weight:bolder;'/>\r\n"
						+ "				</form>"
						+ "            </div>\r\n"
						+ "        </div>");
			}
			out.print("</div>\r\n"
					+ "</body>\r\n"
					+ "</html>");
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
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}