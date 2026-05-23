package com.vinod;

import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/sq")
public class sqServlet extends HttpServlet{

	public void doGet(HttpServletRequest req ,HttpServletResponse res) {

		try {
			
			int k=0;
			
			Cookie cookie[]=req.getCookies();
			
			for(Cookie cookie2 :cookie) {
				if(cookie2.getName().equals("k")) {
					k=Integer.parseInt(cookie2.getValue());
				}
			}
			//HttpSession session=req.getSession();
			
			//int k=(int)session.getAttribute("k");

			//int k=Integer.parseInt(req.getParameter("k"));
			
			PrintWriter po=res.getWriter();
			
			po.println("<html><body bgcolor='cyan'>");
			po.println(" The Addition Is" +k );
			po.println("<body></html>");
			
			//po.printf("Hey I am  Dispatcher");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}
