package com.va.week6.servlet;



import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;

import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;



import com.va.week6.dao.RegisterDao;

import com.va.week6.model.RegisterUser;



/**

 * Servlet implementation class SignupServlet

 */

@WebServlet("/SignupServlet")

public class SignupServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

    private RegisterDao registerDao;

	

	public void init() {

		registerDao = new RegisterDao();

	}  



       

    /**

     * @see HttpServlet#HttpServlet()

     */

    public SignupServlet() {

        super();

        // TODO Auto-generated constructor stub

    }



	/**

	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)

	 */

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// TODO Auto-generated method stub

		response.getWriter().append("Served at: ").append(request.getContextPath());

	}



	/**

	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)

	 */

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String userid = request.getParameter("userid");

		String password = request.getParameter("password");

		String name = request.getParameter("name");

		String address =request.getParameter("address");

		String country = request.getParameter("country");

		String zip = request.getParameter("zip");

		String email = request.getParameter("email");

		String sex =request.getParameter("sex");

		String language=request.getParameter("language");

		String about=request.getParameter("about");

		// TODO Auto-generated method stub

		RegisterUser register = new RegisterUser();

	    register.setUserId(userid);  // --- typecast the value.. 

		register.setPassword(password);

		register.setName(name);

		register.setAddress(address);

		register.setCountry(country);

		register.setZip(zip);

		register.setEmail(email);

		register.setSex(sex);

		register.setLanguage(language);

		register.setAbout(about);

		

		try {

			registerDao.registerUser(register);

		} catch (Exception e) {

			e.printStackTrace();

		}

		response.sendRedirect("NewPage.jsp");

	}



}