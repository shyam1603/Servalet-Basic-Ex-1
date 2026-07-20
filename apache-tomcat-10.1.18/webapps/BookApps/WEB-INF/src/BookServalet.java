import java.io.IOException;  // IT USED TO HANDEL INPUT - OUTPUT ERROR
import java.io.PrintWriter;  // IT IS USED TO SENT THE OUTPUT TO THE BROWSER
import java.sql.Connection;  // IT IS USED TO COONECT TO THE DATABASE
import java.sql.DriverManager;  // IT LOADS JDBC DRIVER INTO THE MEMORY
import java.sql.PreparedStatement;  // TO AVOID SQL INJECTION
import java.sql.ResultSet;  // IT IS USED TO STORE THE DATA RETURN FROM THE SELECT QUERY

import jakarta.servlet.http.HttpServlet; // IT IS A BASE CLASS FOR CREATING THE HTTP SERVLET
import jakarta.servlet.http.HttpServletRequest;  // IT IS USED TO GET THE DATA FROM THE CLINT
import jakarta.servlet.http.HttpServletResponse; // IT IS USED TO SEND THE DATA TO THE CLINT

public class BookServlet extends HttpServlet{

    // Handles GET request
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) // doGet - It handels the get method from the browser
        throws IOException{ //Handel the error

            // SET response type
            res.setContentType("text/html");// It tells the browser that response it html
            PrintWriter out = res.getWriter(); // It create a output string to write the html to the browser

            // getch keyword hold the output in the string 

            // Get search keyword from HTML form
            String key = req.getParameter("key");  // it read search keyword sent from the html form input name key

            try{
                Class.forName("org.postgresql.Driver");

                Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require&connectTimeout=10",
                    "postgres.qystvrbeeufxmrlsgvid",
                    "samdj3d12345@"
                );

                String sql = "SELECT * FROM public.books WHERE title ILIKE ? OR author ILIKE ?"; // it selects the all record from the books table // ILIKE in case insensetive search

                PreparedStatement ps = con.prepareStatement(sql); // that is used for parsial search
                    ps.setString(1, "%" + key + "%"); // partial mathing
                ps.setString(2, "%" + key + "%");

                // Execute query
                ResultSet rs = ps.executeQuery(); // 

                // Display result in HTMl table
                out.println("<h2>Book List</h2>"); 
                out.println("<table border='1'>");
                out.println("<tr><th>Title</th><th>Author</th><th>Price</th></tr>");

                while(rs.next()){
                    out.println("<tr>");
                    out.println("<td>" + rs.getString("title") + "</td>");
                    out.println("<td>" + rs.getString("author") + "</td>");
                    out.println("<td>" + rs.getInt("price") + "</td>");
                    out.println("</tr>");
                }

                out.println("</table>");

                // Close connection
                con.close();
                
            }
            catch(Exception e){
                out.println("<p>Error:"+ e + "</p>");
            }

        }
}