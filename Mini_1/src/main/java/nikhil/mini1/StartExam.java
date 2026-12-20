package nikhil.mini1;

import java.util.Arrays;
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
public class StartExam extends HttpServlet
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
			this.ps = this.con.prepareStatement("SELECT * FROM Question WHERE EXAM_ID=? ORDER BY Q_ID");
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res)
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
			res.setContentType("text/html;charset=UTF-8");
			PrintWriter out=res.getWriter();
			String[] ques=new String[0];
			String[] optA=new String[0];
			String[] optB=new String[0];
			String[] optC=new String[0];
			String[] optD=new String[0];
			String[] ans=new String[0];
			ResultSet rs=this.ps.executeQuery();
			while(rs.next())
			{
				ques=append(ques,rs.getString(3));
				optA=append(optA,rs.getString(4));
				optB=append(optB,rs.getString(5));
				optC=append(optC,rs.getString(6));
				optD=append(optD,rs.getString(7));
				ans=append(ans,"");
			}
			if(ques.length == 0)
			{
			    out.println("<h2>No questions available for this exam!</h2>");
			    return;
			}
			else
			{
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
						+ "        .s3\r\n"
						+ "        {\r\n"
						+ "            background-color: aquamarine;\r\n"
						+ "            width: 1500px;\r\n"
						+ "            height: 600px;\r\n"
						+ "            margin-left: 8px;\r\n"
						+ "            border-radius: 10px;\r\n"
						+ "            padding-top: 20px;\r\n"
						+ "        }\r\n"
						+ "        .s4\r\n"
						+ "        {\r\n"
						+ "            background-color: violet;\r\n"
						+ "            border: 13px blueviolet solid;\r\n"
						+ "            width: 100px;\r\n"
						+ "            text-align: center;\r\n"
						+ "            height: 72px;\r\n"
						+ "            padding-top: 40px;\r\n"
						+ "            margin-left: 20px;\r\n"
						+ "            font-weight: bolder;\r\n"
						+ "            font-size: 30px;\r\n"
						+ "            border-radius: 50%;\r\n"
						+ "            cursor: default;\r\n"
						+ "        }\r\n"
						+ "        .s5\r\n"
						+ "        {\r\n"
						+ "            padding-top: 50px;\r\n"
						+ "            padding-left: 20px;\r\n"
						+ "            font-weight: bolder;\r\n"
						+ "            font-size: 25px;\r\n"
						+ "        }\r\n"
						+ "        .s6\r\n"
						+ "        {\r\n"
						+ "            padding-left: 60px;\r\n"
						+ "        }\r\n"
						+ "        .rad\r\n"
						+ "        {\r\n"
						+ "            cursor: pointer;\r\n"
						+ "            border: none;\r\n"
						+ "            outline: none;\r\n"
						+ "            width: 18px;\r\n"
						+ "            height: 18px;\r\n"
						+ "        }\r\n"
						+ "    </style>\r\n"
						+ "    <script>\r\n"
						+ "        var pos=0;\r\n"
						+ "        var ques="+convert(ques)+";\r\n"
						+ "        var optionA="+convert(optA)+";\r\n"
						+ "        var optionB="+convert(optB)+";\r\n"
						+ "        var optionC="+convert(optC)+";\r\n"
						+ "        var optionD="+convert(optD)+";\r\n"
						+ "        var answers="+convert(ans)+";\r\n"
						+ "        window.onload = displayQuestion;\r\n"
						+ "		   function displayQuestion()\r\n"
						+ "			{\r\n"
						+ "    document.getElementById(\"num\").innerHTML=pos+1;\r\n"
						+ "    document.getElementById(\"ques\").innerHTML=ques[pos];\r\n"
						+ "\r\n"
						+ "    document.getElementById(\"opA\").innerHTML=optionA[pos];\r\n"
						+ "    document.getElementById(\"opB\").innerHTML=optionB[pos];\r\n"
						+ "    document.getElementById(\"opC\").innerHTML=optionC[pos];\r\n"
						+ "    document.getElementById(\"opD\").innerHTML=optionD[pos];\r\n"
						+ "\r\n"
						+ "    loadAnswer();\r\n"
						+ "}"
						+ "        function changeleft()\r\n"
						+ "        {\r\n"
						+ "            saveAnswer();\r\n"
						+ "\r\n"
						+ "            if(pos>0)\r\n"
						+ "            {\r\n"
						+ "                pos--;\r\n"
						+ "            }\r\n"
						+ "            else\r\n"
						+ "            {\r\n"
						+ "                pos=ques.length-1;\r\n"
						+ "            }\r\n"
						+ "            document.getElementById(\"num\").innerHTML=pos+1;\r\n"
						+ "            document.getElementById(\"ques\").innerHTML=ques[pos];\r\n"
						+ "            document.getElementById(\"opA\").innerHTML=optionA[pos];\r\n"
						+ "            document.getElementById(\"opB\").innerHTML=optionB[pos];\r\n"
						+ "            document.getElementById(\"opC\").innerHTML=optionC[pos];\r\n"
						+ "            document.getElementById(\"opD\").innerHTML=optionD[pos];\r\n"
						+ "\r\n"
						+ "            loadAnswer();\r\n"
						+ "        }\r\n"
						+ "\r\n"
						+ "        function changeright()\r\n"
						+ "        {\r\n"
						+ "            saveAnswer();\r\n"
						+ "\r\n"
						+ "            if(pos<ques.length-1)\r\n"
						+ "            {\r\n"
						+ "                pos++;\r\n"
						+ "            }\r\n"
						+ "            else\r\n"
						+ "            {\r\n"
						+ "                pos=0\r\n"
						+ "            }\r\n"
						+ "            document.getElementById(\"num\").innerHTML=pos+1;\r\n"
						+ "            document.getElementById(\"ques\").innerHTML=ques[pos];\r\n"
						+ "            document.getElementById(\"opA\").innerHTML=optionA[pos];\r\n"
						+ "            document.getElementById(\"opB\").innerHTML=optionB[pos];\r\n"
						+ "            document.getElementById(\"opC\").innerHTML=optionC[pos];\r\n"
						+ "            document.getElementById(\"opD\").innerHTML=optionD[pos];\r\n"
						+ "\r\n"
						+ "            loadAnswer();\r\n"
						+ "        }\r\n"
						+ "\r\n"
						+ "        document.addEventListener(\"keydown\", function(event)\r\n"
						+ "        {\r\n"
						+ "            if(event.key == \"ArrowLeft\")\r\n"
						+ "            {\r\n"
						+ "                changeleft();\r\n"
						+ "            }\r\n"
						+ "            else if(event.key == \"ArrowRight\")\r\n"
						+ "            {\r\n"
						+ "                changeright();\r\n"
						+ "            }\r\n"
						+ "        });\r\n"
						+ "\r\n"
						+ "        function saveAnswer()\r\n"
						+ "        {\r\n"
						+ "            var selected = document.querySelector('input[name=\"Q1\"]:checked');\r\n"
						+ "\r\n"
						+ "            if(selected != null)\r\n"
						+ "            {\r\n"
						+ "                answers[pos] = selected.value;\r\n"
						+ "            }\r\n"
						+ "        }\r\n"
						+ "\r\n"
						+ "        function loadAnswer()\r\n"
						+ "        {\r\n"
						+ "            var radios = document.querySelectorAll('input[name=\"Q1\"]');\r\n"
						+ "\r\n"
						+ "            for(var i=0; i<radios.length; i++)\r\n"
						+ "            {\r\n"
						+ "                radios[i].checked = false;\r\n"
						+ "\r\n"
						+ "                if(radios[i].value == answers[pos])\r\n"
						+ "                {\r\n"
						+ "                    radios[i].checked = true;\r\n"
						+ "                }\r\n"
						+ "            }\r\n"
						+ "        } \r\n"
						+ "function submitQuiz()\r\n"
						+ "{\r\n"
						+ "    saveAnswer();\r\n"
						+ "\r\n"
						+ "    document.getElementById(\"ans_s\").value = answers.join(\",\");\r\n"
						+ "    document.getElementById(\"que_s\").value = ques.join(\",\");\r\n"
						+ "\r\n"
						+ "    return true;\r\n"
						+ "}"
						+ "    </script>\r\n"
						+ "</head>\r\n"
						+ "<body bgcolor=\"rgb(177, 245, 7)\" style=\"cursor: default;\">\r\n"
						+ "    <div class=\"s1\">\r\n"
						+ "        <div>\r\n"
						+ "            <font class=\"s11\"><font color=\"darkblue\">SRI</font> <font color=\"sky-blue\">PARAYANA</font> <font color=\"blue\">QUIZ</font></font>\r\n"
						+ "        </div>\r\n"
						+ "        <div class=\"s2\">\r\n"
						+ "            <div style=\"position: absolute; top: 1px; right: 110px;font-size: larger; font-weight: bolder;color: blueviolet;font-family: Arial, Helvetica, sans-serif;white-space: nowrap;\">Hello <font id=\"name\">"+name+"</font></div>\r\n"
						+ "        </div>\r\n"
						+ "    </div>\r\n"
						+ "    <br/>\r\n"
						+ "    <div class=\"s3\">\r\n"
						+ "        <div style=\"display: flex;\">\r\n"
						+ "            <div class=\"s4\">\r\n"
						+ "                <font id=\"num\">1</font>\r\n"
						+ "            </div>\r\n"
						+ "            <div class=\"s5\">\r\n"
						+ "                <font id=\"ques\"></font>\r\n"
						+ "            </div>\r\n"
						+ "        </div>\r\n"
						+ "        <br/><br/><br/><br/>\r\n"
						+ "        <div class=\"s6\">\r\n"
						+ "            <form action='./submitExam' method='post' onsubmit='return submitQuiz()'>\r\n"
						+ "                <input type=\"radio\" id=\"radA\" name=\"Q1\" value=\"A\" class=\"rad\" style=\"accent-color: red;\"><font style=\"font-weight: bolder;font-size: 25px;color: red;background-color: aliceblue;margin-left: 10px;border-radius: 10px;\" id=\"opA\"></font>\r\n"
						+ "                <br/><br/><br/><br/>\r\n"
						+ "                <input type=\"radio\" id=\"radB\" name=\"Q1\" value=\"B\" class=\"rad\" style=\"accent-color:blue;\"><font style=\"font-weight: bolder;font-size: 25px;color: blue;background-color: aliceblue;margin-left: 10px;border-radius: 10px;\" id=\"opB\"></font>\r\n"
						+ "                <br/><br/><br/><br/>\r\n"
						+ "                <input type=\"radio\" id=\"radC\" name=\"Q1\" value=\"C\" class=\"rad\" style=\"accent-color: green;\"><font style=\"font-weight: bolder;font-size: 25px;color: green;background-color: aliceblue;margin-left: 10px;border-radius: 10px;\" id=\"opC\"></font>\r\n"
						+ "                <br/><br/><br/><br/>\r\n"
						+ "				   <input type='hidden' name='ans_s' id='ans_s' /> \r\n"
						+ "				   <input type='hidden' name='que_s' id='que_s' /> \r\n"
						+ "				   <input type='hidden' name='examId' value='"+examId+"' /> \r\n"
						+ "                <input type=\"radio\" id=\"radD\" name=\"Q1\" value=\"D\" class=\"rad\" style=\"accent-color: goldenrod;\"><font style=\"font-weight: bolder;font-size: 25px;color: goldenrod;background-color: aliceblue;margin-left: 10px;border-radius: 10px;\" id=\"opD\"></font>  \r\n"
						+ "                <input type=\"submit\" value=\"Submit\" style=\"position: absolute;right: 35px;height: 50px;width: 100px;text-align: center;border: none;border-radius: 10px;font-weight: bolder;font-size: 20px;background-color: darkblue;color: lawngreen;cursor: pointer;bottom: 25px;\"/>  \r\n"
						+ "            </form>\r\n"
						+ "        </div>\r\n"
						+ "        <br/>\r\n"
						+ "        <div style=\"padding-left: 45px;padding-top: 20px;display: flex;\">\r\n"
						+ "            <div>\r\n"
						+ "                <input type=\"button\" value=\"<\" style=\"height: 60px;width: 60px;border-radius: 100%;font-weight: bolder;border: 8px black solid;font-size: 28px;cursor: pointer;color: darkblue;background-color: lightskyblue;\" onclick=\"changeleft()\"/>\r\n"
						+ "            </div>\r\n"
						+ "            <div style=\"padding-left: 1180px;\">\r\n"
						+ "                <input type=\"button\" value=\">\" style=\"height: 60px;width: 60px;border-radius: 100%;font-weight: bolder;border: 8px black solid;font-size: 28px;cursor: pointer;color: darkblue;background-color: lightskyblue;\" onclick=\"changeright()\"/>\r\n"
						+ "            </div>\r\n"
						+ "        </div>\r\n"
						+ "    </div>\r\n"
						+ "</body>\r\n"
						+ "</html>");
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	private String[] append(String[] ques, String string)

	{

	    String[] temp = Arrays.copyOf(ques, ques.length + 1);

	    temp[ques.length] = string;

	    return temp;

	}
	
	private String convert(String[] arr)
	{
	    String result = "[";

	    for(int i=0; i<arr.length; i++)
	    {
	        String s = arr[i];

	        s = s.replace("\\", "\\\\");
	        s = s.replace("\"", "\\\"");
	        s = s.replace("\n", "\\n");
	        s = s.replace("\r", "\\r");

	        result = result + "\"" + s + "\"";

	        if(i < arr.length-1)
	        {
	            result = result + ",";
	        }
	    }

	    result = result + "]";
	    return result;
	}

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