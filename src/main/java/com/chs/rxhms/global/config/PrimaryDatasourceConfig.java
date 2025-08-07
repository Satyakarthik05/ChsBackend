package com.chs.rxhms.global.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
	    basePackages = {
	            "org.chsframework.core.commons.repository",
	            "com.chs.rxhms.customerprofile.repository"  ,
                "com.chs.rxhms.voipcalling.repository"  ,
                "com.chs.rxhms.Gps.repository"    ,
                "com.chs.rxhms.chatbot.repository"          
	        },
	    entityManagerFactoryRef = "primaryEntityManagerFactory",
	    transactionManagerRef = "primaryTransactionManager"
	)
@EntityScan(basePackages = {
	    "org.chsframework.core.commons.entity",
	    "com.chs.rxhms.customerprofile.entity",
        "com.chs.rxhms.voipcalling.entity",
        "com.chs.rxhms.Gps.entity",
        "com.chs.rxhms.chatbot.entity"
	    })
public class PrimaryDatasourceConfig {

    @Bean(name = "primaryProperties")
    @Primary
    @ConfigurationProperties("spring.datasource.primary")
    public DataSourceProperties dataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean(name = "primaryDatasource")
    @ConfigurationProperties(prefix = "spring.datasource.primary")
    public DataSource dataSource(@Qualifier("primaryProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder().build();
    }

    @Primary
    @Bean(name = "primaryEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("primaryDatasource") DataSource datasource) {
    	 Map<String, Object> properties = new HashMap<>();
         properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
         properties.put("hibernate.hbm2ddl.auto", "none");
         properties.put("hibernate.show_sql", false);
         properties.put("hibernate.format_sql", true);
         properties.put("hibernate.naming.strategy", "org.hibernate.cfg.ImprovedNamingStrategy");

        return builder
            .dataSource(datasource)
            .packages("com.chs.rxhms.customerprofile.entity","org.chsframework.core.commons.entity","com.chs.rxhms.voipcalling.entity","com.chs.rxhms.Gps.entity","com.chs.rxhms.chatbot.entity")
            .persistenceUnit("primary")
            .properties(properties)
            .build();
    }

    @Primary
    @Bean(name = "primaryTransactionManager")
    public PlatformTransactionManager transactionManager(
            @Qualifier("primaryEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
    
    

}
