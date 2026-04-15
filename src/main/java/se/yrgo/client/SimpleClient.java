package se.yrgo.client;


import org.springframework.context.support.ClassPathXmlApplicationContext;
import se.yrgo.services.customers.CustomerManagementService;

public class SimpleClient {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext container = new
                ClassPathXmlApplicationContext(("application.xml"));

        try {
            CustomerManagementService customerService =
                    container.getBean("customerManagementService", CustomerManagementService.class);

            customerService.getAllCustomers().forEach(System.out::println);

        } finally {
            container.close();
        }

    }
}