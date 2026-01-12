import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/add")
public class add extends HttpServlet{
     public void doPost(HttpServletRequest request,HttpServletResponse response)
                      throws IOException{
                      
                      response.setContentType("text/html");
                     PrintWriter out = response.getWriter();

                    int a = Integer.parseInt(request.getParameter("n1"));
                    int b = Integer.parseInt(request.getParameter("n2"));

                    int sum = a + b;
                    out.println("Addition is:");
                    out.println("<h2>Sum = " + sum + "</h2>");
                      out.println("<a href='add'>Go back>/a>");
                     }
                     
          public void doGet(HttpServletRequest request,HttpServletResponse response)
                      throws IOException{
                      response.setContentType("text/html");
                      PrintWriter out = response.getWriter();
                      
                    out.println("<h2>Add two number</h2>");
                    out.println("<form method='Post'>");
                    out.println("Number 1:<input type='text' name=n1><br>");
                    out.println("Number 2:<input type='text' name=n2><br>");
                    out.println("<input type='submit' value='add'>");
                    out.println("</form>"); 
                 }
                 }
                      
                                 
