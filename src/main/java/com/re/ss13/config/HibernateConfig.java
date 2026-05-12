package com.re.ss13.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement

public class HibernateConfig {
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/ptit_javawebapplication_session13?createDatabaseIfNotExist=true");
        dataSource.setUsername("root");
        dataSource.setPassword("SA2882624SA");
        return dataSource;
    }

    @Bean
    public Properties properties() {
        Properties properties = new Properties();
        // Tại sao thiếu hibernate.dialect lại khiến Hibernate không thể khởi động?
        // Vì Hibernate ko detect được đang sài dbms nào nên không thể khởi động
        // Thuộc tính nào giúp Hibernate tự động tạo bảng (medicines, prescriptions) từ Java Class?
        // hibernate.hbm2ddl.auto=update tức là sẽ tự động tạo bảng trong db theo entity trong java class nếu thiếu
        properties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        properties.setProperty("hibernate.hbm2ddl.auto", "update");
        properties.setProperty("hibernate.show_sql", "true");
        return properties;
    }

    @Bean
    public LocalSessionFactoryBean dataLocalSessionFactoryBean(Properties properties, DataSource dataSource) {
        LocalSessionFactoryBean localSessionFactoryBean = new LocalSessionFactoryBean();
        localSessionFactoryBean.setDataSource(dataSource);
        localSessionFactoryBean.setPackagesToScan("com.re.ss13.entity");
        localSessionFactoryBean.setHibernateProperties(properties);
        return localSessionFactoryBean;
    }
}

