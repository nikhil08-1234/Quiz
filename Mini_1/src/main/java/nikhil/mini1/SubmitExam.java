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
public class SubmitExam extends HttpServlet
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
			this.ps=this.con.prepareStatement("SELECT CORRECT_OPTION,QUESTION_TEXT FROM QUESTION WHERE EXAM_ID=? ORDER BY Q_ID");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res)
	{
		res.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
		res.setHeader("Pragma", "no-cache");
		res.setDateHeader("Expires", 0);
		try 
		{
			HttpSession session = req.getSession(false);

			String name = "";

			if(session != null)
			{
			    name = (String)session.getAttribute("name");
			}
			int examId = Integer.parseInt(req.getParameter("examId"));
			this.ps.setInt(1, examId);
			PrintWriter out=res.getWriter();
			res.setContentType("text/html");
			String ans=req.getParameter("ans_s");
			String[] answers = ans.split(",", -1);
			ResultSet rs=this.ps.executeQuery();
			int i=0;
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
					+ "            right: 25px;\r\n"
					+ "            top: 40px;\r\n"
					+ "        }\r\n"
					+ "			.modal \r\n"
					+ "        {\r\n"
					+ "            display: none;\r\n"
					+ "            position: fixed;\r\n"
					+ "            top: 0;\r\n"
					+ "            left: 0;\r\n"
					+ "            width: 100%;\r\n"
					+ "            height: 100%;\r\n"
					+ "            background: rgba(0,0,0,0.5);\r\n"
					+ "        }\r\n"
					+ "\r\n"
					+ "        .box \r\n"
					+ "        {\r\n"
					+ "            background-color: aliceblue;\r\n"
					+ "            width: 60%;\r\n"
					+ "            height: 200px;\r\n"
					+ "            margin: 30px auto;\r\n"
					+ "            border-radius: 5px;\r\n"
					+ "        }\r\n"
					+ "\r\n"
					+ "        .close \r\n"
					+ "        {\r\n"
					+ "            float: right;\r\n"
					+ "            font-size: 25px;\r\n"
					+ "            cursor: pointer;\r\n"
					+ "            padding: 10px;\r\n"
					+ "        }"
					+ "    </style>\r\n"
					+ "</head>\r\n"
					+ "<body bgcolor=\"rgb(177, 245, 7)\" style=\"cursor: default;\">\r\n"
					+ "    <div class=\"s1\">\r\n"
					+ "        <div>\r\n"
					+ "            <font class=\"s11\"><font color=\"darkblue\">SRI</font> <font color=\"sky-blue\">PARAYANA</font> <font color=\"blue\">QUIZ</font></font>\r\n"
					+ "        </div>\r\n"
					+ "        <div class=\"s2\">\r\n"
					+ "            <div style=\"position: absolute; right: 150px;font-size: larger; font-weight: bolder;color: blueviolet;font-family: Arial, Helvetica, sans-serif;white-space: nowrap;\">Hello <font id=\"name\">"+name+"</font></div>\r\n"
					+ "        </div>\r\n"
					+ "    </div>\r\n"
					+ "    <br/>\r\n"
					+ "<h2 align=\"center\" style=\"color: aliceblue;\"><ins>Results</ins></h2>"
					+ "    <table border=\"1\" style=\"background-color: aliceblue;width: 100%;text-align: center;border: 2px black solid;\">\r\n"
					+ "        <tr>\r\n"
					+ "            <th>Question No</th>\r\n"
					+ "            <th>Selected Option</th>\r\n"
					+ "            <th>Correct Option</th>\r\n"
					+ "            <th>Result</th>\r\n"
					+ "            <th>Question</th>\r\n"
					+ "        </tr>");
			while(rs.next())
			{
				out.print("<tr>\r\n"
						+ "            <td>"+i+1+"</td>\r\n"
						+ "            <td>"+answers[i]+"</td>\r\n"
						+ "            <td>"+rs.getString(1)+"</td>\r\n");
				if(answers[i].equals(rs.getString(1)))
				{
					out.println("<td style=\"color: green;font-weight: bolder;\">T</td>");
				}
				else
				{
					out.print("<td style=\"color: red;font-weight: bolder;\">F</td>");
				}
				out.print("<td><a href=\"#\" onclick=\"openBox('"+rs.getString(2)+"'); return false;\">Click Here</a>\r\n"
						+ "                <div class=\"modal\" id=\"popup\">\r\n"
						+ "                    <div class=\"box\">\r\n"
						+ "                        <span class=\"close\" onclick=\"closeBox()\">×</span>\r\n"
						+ "                        <br/><br/><br/><br/><br/>\r\n"
						+ "                        <font id=\"question\" style=\"padding-left: 40px;font-weight: bolder;font-size: 22px;\"></font>\r\n"
						+ "                    </div>\r\n"
						+ "                </div>\r\n"
						+ "           </td>\r\n"
						+ "        </tr>");
				i++;
			}
			out.print("</table>\r\n"
					+ "<br/>\r\n"
					+ "    <br/>\r\n"
					+ "    <a href=\"./avail\" style=\"background-color: aliceblue;text-decoration: none;font-weight: bolder;margin-left: 720px;display: block;width: 45px;padding-left: 20px;\">OK</a>"
					+ "<script>\r\n"
					+ "function openBox(q)\r\n"
					+ "{\r\n"
					+ "    document.getElementById(\"popup\").style.display = \"block\";\r\n"
					+ "\r\n"
					+ "    document.getElementById(\"question\").innerHTML = q;\r\n"
					+ "}\r\n"
					+ "\r\n"
					+ "function closeBox()\r\n"
					+ "{\r\n"
					+ "    document.getElementById(\"popup\").style.display = \"none\";\r\n"
					+ "}"
					+ "</script>"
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