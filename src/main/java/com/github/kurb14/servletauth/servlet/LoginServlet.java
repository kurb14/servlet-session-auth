package com.github.kurb14.servletauth.servlet;

import com.github.kurb14.servletauth.config.SpringContextListener;
import com.github.kurb14.servletauth.dto.ReadUserDto;
import com.github.kurb14.servletauth.exception.InvalidInputException;
import com.github.kurb14.servletauth.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.ApplicationContext;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        var springContext = (ApplicationContext) getServletContext().getAttribute(SpringContextListener.SPRING_CONTEXT);
        springContext.getAutowireCapableBeanFactory().autowireBean(this);
        userService = springContext.getBean(UserService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            ReadUserDto user = userService.login(req.getParameter("login"), req.getParameter("password"));
            HttpSession session = req.getSession();
            req.changeSessionId();
            session.setAttribute("user", user);
            resp.sendRedirect(req.getContextPath().concat("/user"));
        } catch (InvalidInputException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errors", e.getErrors());
            doGet(req, resp);
        }
    }
}
