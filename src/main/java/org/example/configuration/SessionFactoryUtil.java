package org.example.configuration;
import org.example.entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class SessionFactoryUtil {

    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();

                configuration.addAnnotatedClass(TransportCompany.class);
                configuration.addAnnotatedClass(Employee.class);
                configuration.addAnnotatedClass(Vehicle.class);
                configuration.addAnnotatedClass(Client.class);
                configuration.addAnnotatedClass(Transport.class);

                ServiceRegistry serviceRegistry =
                        new StandardServiceRegistryBuilder()
                                .applySettings(configuration.getProperties())
                                .build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
            } catch (Exception e) {
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }
}

//package org.example.configuration;
//
//import org.example.entity.*;
//        import org.hibernate.SessionFactory;
//import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
//import org.hibernate.cfg.Configuration;
//import org.hibernate.service.ServiceRegistry;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.Properties;
//
//public class SessionFactoryUtil {
//
//    private static SessionFactory sessionFactory;
//
//    public static SessionFactory getSessionFactory() {
//        if (sessionFactory == null) {
//            try {
//                Configuration configuration = new Configuration();
//
//                // Load properties from src/main/resources/hibernate.properties
//                Properties props = new Properties();
//                try (InputStream in = SessionFactoryUtil.class.getClassLoader().getResourceAsStream("hibernate.properties")) {
//                    if (in == null) {
//                        throw new IllegalStateException("hibernate.properties not found in classpath (src/main/resources).");
//                    }
//                    props.load(in);
//                } catch (IOException e) {
//                    throw new IllegalStateException("Failed to load hibernate.properties", e);
//                }
//
//                // Recommended defaults
//                props.putIfAbsent("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
//                props.putIfAbsent("hibernate.show_sql", "false");
//                props.putIfAbsent("hibernate.format_sql", "true");
//
//                configuration.setProperties(props);
//
//                // Register entity classes
//                configuration.addAnnotatedClass(TransportCompany.class);
//                configuration.addAnnotatedClass(Employee.class);
//                configuration.addAnnotatedClass(Vehicle.class);
//                configuration.addAnnotatedClass(Client.class);
//                configuration.addAnnotatedClass(Transport.class);
//
//                ServiceRegistry serviceRegistry =
//                        new StandardServiceRegistryBuilder()
//                                .applySettings(configuration.getProperties())
//                                .build();
//
//                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
//            } catch (Exception e) {
//                throw new ExceptionInInitializerError(e);
//            }
//        }
//        return sessionFactory;
//    }
//}
//
//
