package com.profilepage;

import java.io.IOException;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username = req.getParameter("Username");
		String email = req.getParameter("Email");
		String pass = req.getParameter("Password");
		String gender = req.getParameter("Gender");
		String country = req.getParameter("Country");
		
		PrintWriter out = resp.getWriter();	
		
		try {
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/register", "root", "2807");
			PreparedStatement ps = c.prepareStatement("insert into registration(Username,Email,Password,Gender,Country)values(?,?,?,?,?)");
		
				ps.setString(1, username);	
				ps.setString(2, email);
				ps.setString(3, pass);
				ps.setString(4, gender);
				ps.setString(5, country);
				
				int row = ps.executeUpdate();
				
				if(row>0) {
					
					resp.sendRedirect("login.html");
				}
				else {
					out.println("<h3>Registration failed.</h3");
					
				}
				c.close();
	}
			catch(Exception e) {
				
				out.println("Error = " + e.getMessage());
			}
	}
}
