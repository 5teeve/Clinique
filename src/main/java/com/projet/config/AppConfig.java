package com.projet.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import java.util.Map;

@Configuration
@PropertySource("classpath:application.properties")
@ComponentScan(basePackages = {"com.projet.repository", "com.projet.messaging", "com.projet.service"})
@EnableJpaRepositories(basePackages = "com.projet.repository")
@EnableTransactionManagement
public class AppConfig {

    @Autowired
    private Environment environment;

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(valeur("CLINIQUE_DB_DRIVER", "db.driver", "com.mysql.cj.jdbc.Driver"));
        dataSource.setUrl(valeur("CLINIQUE_DB_URL", "db.url", "jdbc:mysql://localhost:3306/clinique"));
        dataSource.setUsername(valeur("CLINIQUE_DB_USERNAME", "db.username", "root"));
        dataSource.setPassword(valeur("CLINIQUE_DB_PASSWORD", "db.password", ""));
        return dataSource;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean entityManagerFactory = new LocalContainerEntityManagerFactoryBean();
        entityManagerFactory.setDataSource(dataSource);
        entityManagerFactory.setPackagesToScan("com.projet.model");
        entityManagerFactory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        entityManagerFactory.setJpaPropertyMap(Map.of(
                "hibernate.dialect", "org.hibernate.dialect.MySQLDialect",
                "hibernate.hbm2ddl.auto", "none",
                "hibernate.physical_naming_strategy",
                "org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl"));
        return entityManagerFactory;
    }

    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    /**
     * Priorite a la variable d'environnement, puis au fichier properties, puis
     * a la valeur par defaut.
     */
    private String valeur(String variableEnvironnement, String propriete, String defaut) {
        String valeur = System.getenv(variableEnvironnement);
        if (valeur == null || valeur.isBlank()) {
            valeur = environment.getProperty(propriete);
        }
        return (valeur == null || valeur.isBlank()) ? defaut : valeur;
    }
}
