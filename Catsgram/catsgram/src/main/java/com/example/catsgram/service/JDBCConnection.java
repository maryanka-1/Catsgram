package com.example.catsgram.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Component;

import java.sql.DriverManager;

//@Component
//public class JDBCConnection {
//   public JdbcTemplate getConnection(){
//       DriverManagerDataSource ds = new DriverManagerDataSource();
//       ds.setDriverClassName("org.postgresql.Driver");
//       ds.setUrl("jdbc:postgresql://localhost:5432/cats");
//       ds.setUsername("kitty");
//       ds.setPassword("purrrrrr");
//       return new JdbcTemplate(ds);
//   }
//}
