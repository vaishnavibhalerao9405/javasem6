import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/concat")
public class concat extends HttpServlet{
     public void doGet(HttpServletRequest request,HttpServletResponse response)
                      throws IOException{
                      response.setContentType("text/html");
                       PrintWriter out = response.getWriter();

                      String s1=request.getParameter("s1");
                      String s2=request.getParameter("s2");
                      String result=s1+s2;
                      out.println("<h2>concatinated servlet string</h2>");
                      out.println("<p>"+result+"</p>");
                      }
}


