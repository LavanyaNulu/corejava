package com.exeptionHandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CheckedEx1 {

	public static void main(String[] args)
			throws IOException, InterruptedException, ClassNotFoundException, SQLException {
		System.out.println("Main Method Started");

//		if the file path is wrong then FileNotFoundExcepton occurs.
//		File f = new File("C:\\Users\\nulul\\OneDrive\\Desktop\\VcubeJava\\ExceptionHandling");
//		f.createNewFile();Unhandled exception type IOException - If you write this line you must need to throws IOException
//		boolean status = f.createNewFile();
//		if(status) {
//			System.out.println("File Created!!!");
//		} else {
//			System.out.println("something went wrong");
//		}

//		If we want to read the data from file we will use FileReader class.
//		
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch77", "root", "Lavanya@9122");

		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("select * from student");
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println("--------------");
		}

	}

}
