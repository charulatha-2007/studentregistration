package studentservlet;

import jakarta.servlet.ServletException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class STUDENTSERVLET
 */
@WebServlet("/STUDENTSERVLET")
public class STUDENTSERVLET extends HttpServlet {
	protected void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

		res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String roll = req.getParameter("roll");
        String dept = req.getParameter("dept");
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/srm",
                "root",
                "root"
            );

            String sql = "INSERT INTO students (name, roll, dept) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            
            ps.setString(1, name);
            ps.setString(2,roll);
            ps.setString(3, dept);

            ps.executeUpdate();   // 👈 no rows check

            out.println("Inserted Successfully");

            con.close();
        } catch (Exception e) {
            out.println("Insertion Failed");
            out.println(e);
        }
    }
}
