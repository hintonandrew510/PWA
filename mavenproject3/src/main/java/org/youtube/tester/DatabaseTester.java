/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.tester;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Hashtable;
import javax.naming.NamingException;
import org.h2.jdbcx.JdbcDataSource;
import java.sql.Connection;


/**
 *
 * @author andrewhinton
 */
public class DatabaseTester {

    public static void main(String args[]) throws Exception {
        Context initContext = new InitialContext();
        Context envContext = (Context) initContext.lookup("java:comp/env");
        
          JdbcDataSource ds = new JdbcDataSource();
        ds.setURL("jdbc:h2:file:/Users/andrewhinton/Documents/GitHub/PWA/mavenproject3/data/appdb;DB_CLOSE_DELAY=-1");
        ds.setUser("sa");
        ds.setPassword("");

        try (Connection conn = ds.getConnection()) {
            System.out.println("Connected to: " + conn.getMetaData().getDatabaseProductName());
        }
    }

}
