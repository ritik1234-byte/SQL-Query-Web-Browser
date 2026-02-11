package controller;
import javax.servlet.http.*;

import javax.servlet.*;
import java.sql.*;
import java.io.*;

public class QueryBrowser extends HttpServlet {
	
       
   
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	PrintWriter out=null;
	out=response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("</head>");
		out.println("<body>");
		
		out.println("<center>");
		
		out.println("<font color=red font=7>S</font>");
		out.println("<font color=black font=7>Q</font>");
		out.println("<font color=blue font=7>L</font>");
		out.println("<font color=green font=7>Q</font>");
		out.println("<font color=yellow font=7>U</font>");
		out.println("<font color=orange font=7>E</font>");
		out.println("<font color=red font=7>R</font>");
		out.println("<font color=black font=7>Y</font>");
		out.println("<form method=post action=querybrowser>");
		
		out.println("<table border=1>");
		
		
		out.println("<textarea rows=20 cols=100 name=txtsql></textarea>");
		out.println("<br>");
		out.println("<input type=submit value=submit  />");
		out.println("</table>");

		
		out.println("</form>");

		out.println("</center>");

		

		out.println("</body>");
		out.println("</html>");
		
		
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		PrintWriter out=null;
		out=response.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("</head>");
			out.println("<body>");
			
			out.println("<center>");
			
			out.println("<font color=red font=7>S</font>");
			out.println("<font color=black font=7>Q</font>");
			out.println("<font color=blue font=7>L</font>");
			out.println("<font color=green font=7>Q</font>");
			out.println("<font color=yellow font=7>U</font>");
			out.println("<font color=orange font=7>E</font>");
			out.println("<font color=red font=7>R</font>");
			out.println("<font color=black font=7>Y</font>");
			out.println("<form>");
			
			out.println("<table border=1>");
			
			
			out.println("<textarea rows=20 cols=100 name=txtsql></textarea>");
			out.println("<br>");
			out.println("<input type=submit value=submit  />");
			out.println("</table>");
			out.println("</form>");
			try {
			Connection conn=null;
			PreparedStatement ps=null;
			ResultSet rs=null;
			ResultSetMetaData rsmd=null;
			Class.forName("com.mysql.cj.jdbc.Driver");
			out.println("successfully Driver load");
			conn=DriverManager.getConnection("jdbc:mysql://localhost/Productmangementsystem","root","123456");
			out.println("Connection successfully..");
			
			String sql=null;
			sql=request.getParameter("txtsql");
			ps=conn.prepareStatement(sql);
			if(sql.toUpperCase().contains("SELECT")) {
				rs=ps.executeQuery();
				rsmd=rs.getMetaData();
				out.println("<table border=1>");

				out.println("<tr>");
				for( int i=1;i<=rsmd.getColumnCount();i++) {
					out.println("<th>"+rsmd.getColumnName(i)+"</th>");	
				}
				out.println("</tr>");
				while(rs.next()) {
					out.println("<tr>");
					for(int i=1;i<=rsmd.getColumnCount();i++) {
						out.println("<td>"+rs.getString(i)+"</td>");
					}
						out.println("</tr>");
					
					

					
				}
				out.println("</table>");


			
				
			}
			else {
			int n=	ps.executeUpdate();
			out.println("rows affected "+ n);
			}
			
			
			
			}catch(Exception e) {
				out.println(e);
			
			
			
			out.println("</center>");

			

			out.println("</body>");
			out.println("</html>");

}
		
	}

}
