package com.example.w5.listner;

import lombok.extern.log4j.Log4j2;

import javax.servlet.*;
import javax.servlet.annotation.WebListener;

@WebListener
@Log4j2
public class W5AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        log.info("---------init-------------------");
        log.info("---------init-------------------");
        log.info("---------init-------------------");

        ServletContext ServletContext = sce.getServletContext();

        ServletContext.setAttribute("appName", "W2");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        log.info("---------destroy-------------------");
        log.info("---------destroy-------------------");
        log.info("---------destroy-------------------");
    }
}
