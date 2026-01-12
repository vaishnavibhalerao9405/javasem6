import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.time.LocalDateTime;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;


@WebServlet("/date")
public class DateTimeServlet  extends HttpServlet
 {
       public void doGet(HttpServletRequest request, HttpServletResponse response)
              throws ServletException, IOException {

          response.setContentType("date/html");  
          PrintWriter out = response.getWriter();
          
          LocalDateTime now=LocalDateTime.now();
          
          out.println("<h1>current date and time</h1>");
          out.println("<p>"+now+"</p>");
        }
}

