package com.github.kurb14.servletauth.servlet;

import com.github.kurb14.servletauth.config.SpringContextListener;
import com.github.kurb14.servletauth.dto.CreateUserDto;
import com.github.kurb14.servletauth.dto.ReadUserDto;
import com.github.kurb14.servletauth.exception.InvalidInputException;
import com.github.kurb14.servletauth.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;

import java.io.IOException;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        var springContext = (ApplicationContext) getServletContext().getAttribute(SpringContextListener.SPRING_CONTEXT);
        userService = springContext.getBean(UserService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/registration.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        var dto = CreateUserDto.builder()
                .login(req.getParameter("login"))
                .password(req.getParameter("password"))
                .build();

        try {
            userService.register(dto);
            req.getSession().setAttribute("flash", "Registration successful. Please sign in.");
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (InvalidInputException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errors", e.getErrors());
            req.setAttribute("login", dto.getLogin());
            doGet(req, resp);
        }
    }
}
