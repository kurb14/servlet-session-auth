package com.github.kurb14.servletauth.config;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebServlet;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@WebFilter
public class SpringContextListener implements ServletContextListener {
    public static final String SPRING_CONTEXT = "springContext";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        sce.getServletContext().setAttribute(SPRING_CONTEXT, context);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        var context = (AnnotationConfigApplicationContext)
                sce.getServletContext().getAttribute(SPRING_CONTEXT);
        if (context != null) {
            context.close();
        }
    }
}
