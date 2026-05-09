package com.techglobal.connection;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        String realPath = sce.getServletContext().getRealPath("/datos_Txt");
        TxtConfig.init(realPath);
        System.out.println("[TechGlobal] TXT path: " + TxtConfig.BASE_PATH);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {}
}