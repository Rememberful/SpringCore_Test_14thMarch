package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
@PropertySource("com/application.properties")

public class DataBaseConnections {

    @Value("${mysqlurl}")
    private String url;

    @Value("${mysqlpassword}")
    private String password;

    @Value("${mysqlusername}")
    private String user;

    @Value("${mysqlDriverClass}")
    private String driverClassName;

    public Connection mysqlDbConnections() {

        Connection c = null;

        try {

            Class.forName(driverClassName);

            c = DriverManager.getConnection(url, user, password);

            System.out.println("Database connection established");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }

    @Override
    public String toString() {
        return "DataBaseConnections [url=" + url + ", user=" + user + "]";
    }
}