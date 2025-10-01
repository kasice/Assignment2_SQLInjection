package com.va.week6.dao;



import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.PreparedStatement;

import java.sql.SQLException;



import com.va.week6.model.RegisterUser;



public class RegisterDao {

	

	

	public int registerUser(RegisterUser register) throws ClassNotFoundException {

	

		// create SQL statement

				String INSERT_USERS_SQL = " INSERT INTO RegisterUser ( userid,pass,username,address,country,zip,email,sex,userlanguage,about) VALUES (?, ? ,?,?,?,?,?,?,?,?);";

		

				int result = 0;

				Class.forName("com.mysql.cj.jdbc.Driver");



				try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/assign2","root","Cameroun237@")) {

					// prepared statements..

					// week6 is schema/db name - change as per your db, "root" remains same , your

					// pass as per ur db password.

					PreparedStatement ps = connection.prepareStatement(INSERT_USERS_SQL);

					ps.setString(1, register.getUserId());

					ps.setString(2, register.getPassword());

					ps.setString(3, register.getName());

					ps.setString(4, register.getAddress());

					ps.setString(5, register.getCountry());

					ps.setString(6, register.getZip());

					ps.setString(7, register.getEmail());

					ps.setString(8, register.getSex());

					ps.setString(9, register.getLanguage());

					ps.setString(10, register.getAbout());

	//.. do for all other fields.. 

					System.out.println(ps);

					result = ps.executeUpdate();

				} catch (SQLException e) {

					printSQLException(e);

				}

				return result;

	}

	

	private void printSQLException(SQLException ex) {

		for (Throwable e : ex) {

			if (e instanceof SQLException) {



				e.printStackTrace(System.err);

				System.err.println("SQLState: " + ((SQLException) e).getSQLState());

				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());

				System.err.println("Message: " + e.getMessage());

				Throwable t = ex.getCause();

				while (t != null) {

					System.out.println("Cause: " + t);

					t = t.getCause();



				}

				

	}

		}

	}

}

