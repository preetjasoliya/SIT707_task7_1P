package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.LoginService;

/**
 * HTTP endpoint for login requests.
 */
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        System.out.println("[LoginServlet] GET request received");
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        System.out.println("[LoginServlet] POST request received");

        String username = req.getParameter("username");
        String password = req.getParameter("passwd");
        String dob = req.getParameter("dob");

        System.out.println("Login attempt received for username: " + username + ", dob: " + dob);

        boolean isLoginSuccessful = LoginService.login(username, password, dob);
        String loginStatus = isLoginSuccessful ? "success" : "fail";

        resp.setContentType("text/html");

        String htmlResponse = "<html>"
                + "<head><title>" + loginStatus + "</title></head>"
                + "<body>"
                + "<h2>Login status: " + loginStatus + "</h2>"
                + "</body>"
                + "</html>";

        PrintWriter writer = resp.getWriter();
        writer.println(htmlResponse);
    }
}