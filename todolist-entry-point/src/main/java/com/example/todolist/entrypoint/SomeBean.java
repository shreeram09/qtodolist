package com.example.todolist.entrypoint;

import io.quarkus.arc.lookup.LookupIfProperty;
import io.quarkus.liquibase.LiquibaseFactory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import liquibase.Liquibase;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import javax.sql.DataSource;

@LookupIfProperty(name = "my.app.name", stringValue = "demo")
@ApplicationScoped
public class SomeBean {

    @Inject
    LiquibaseFactory liquibaseFactory;

    @Inject
    DataSource datasource;  // This will cause InactiveBeanException if the datasource is not properly configured

    @ConfigProperty(name = "is.sample.enabled", defaultValue = "false")
    boolean isEnabled;

    void method(){
        try(Liquibase liquibase = liquibaseFactory.createLiquibase()) {
            if(isEnabled) {
                System.out.println("Liquibase is enabled and datasource is: " + datasource);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

