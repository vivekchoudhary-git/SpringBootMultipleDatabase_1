package com.vivekSpringBoot.db1.config1;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "entityManagerFactoryBean",basePackages = {"com.vivekSpringBoot.db1.repo1"},transactionManagerRef = "transactionManager")
public class Db1Config {

	@Autowired
	private Environment environment;
	
	@Bean(name = "firstDataSource")
	@Primary
	public DataSource getDataSourceBean() {
		
		DriverManagerDataSource driverManagerDataSource = new DriverManagerDataSource();
		
		driverManagerDataSource.setUrl(environment.getProperty("firstdb.datasource.url"));
		driverManagerDataSource.setDriverClassName(environment.getProperty("firstdb.datasource.driver-class-name"));
		driverManagerDataSource.setUsername(environment.getProperty("firstdb.datasource.username"));
		driverManagerDataSource.setPassword(environment.getProperty("firstdb.datasource.password"));
		
		return driverManagerDataSource;
	}
	
	@Bean(name = "entityManagerFactoryBean")
	@Primary
	public LocalContainerEntityManagerFactoryBean getEntityManagerFactoryBean() {
		
		LocalContainerEntityManagerFactoryBean lcemfBean = new LocalContainerEntityManagerFactoryBean();
		
		lcemfBean.setDataSource(getDataSourceBean());
		
		JpaVendorAdapter adapter = new HibernateJpaVendorAdapter();
		
		lcemfBean.setJpaVendorAdapter(adapter);
		
		 Map<String, String> props = new HashMap<>();
		 props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
		 props.put("hibernate.show_sql", "true");           // check which one is correct show-sql or show_sql 
		 props.put("hibernate.hbm2ddl.auto","update");
		 
		 lcemfBean.setJpaPropertyMap(props);
		 lcemfBean.setPackagesToScan("com.vivekSpringBoot.db1.model1");
		 
		return lcemfBean;
	}
	
	@Bean(name = "transactionManager")
	@Primary
	public PlatformTransactionManager getTransactionManagerBean() {
		
		JpaTransactionManager jpaTransactionManager = new JpaTransactionManager();
		
		jpaTransactionManager.setEntityManagerFactory(getEntityManagerFactoryBean().getObject());
		
		return jpaTransactionManager;
	}
	
}
