package com.vinod;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;



@WebServlet("/add")
public class AddServlet extends HttpServlet{


	public void doGet(HttpServletRequest req,HttpServletResponse res)  {

		try {

			int i,j,k;

			/*ServletConfig ct=getServletConfig();

			PrintWriter pw=res.getWriter();
			pw.print(ct.getInitParameter("name"));
			 */

			i=Integer.parseInt(req.getParameter("ob1"));
			j=Integer.parseInt(req.getParameter("ob2"));

			k=i+j;

			Cookie cookie=new Cookie("k",k + "");
			res.addCookie(cookie);

			//HttpSession session=req.getSession();
			//session.setAttribute("k", k);

			res.sendRedirect("sq");    //URLRewritting

			/*req.setAttribute("k", k);

			RequestDispatcher red=req.getRequestDispatcher("sq");
			red.forward(req, res);
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
