package nikhil.mini1;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

@SuppressWarnings("serial")
public class GetName extends HttpServlet
{
    protected void doGet(HttpServletRequest req,HttpServletResponse res)
            throws ServletException, IOException
    {
        HttpSession session = req.getSession(false);

        res.setContentType("text/plain");

        if(session != null)
        {
            String name =(String)session.getAttribute("name");
            String user =(String)session.getAttribute("username");
            String email=(String)session.getAttribute("email");
            res.getWriter().println(name);
            res.getWriter().println(user);
            res.getWriter().println(email);
        }
    }
}