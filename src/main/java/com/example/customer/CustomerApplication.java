package com.example.customer;

import com.example.customer.entities.Customer;
import com.example.customer.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

@SpringBootApplication
//^^@SpringBootApplication same as enabling:@EnableAutoConfiguration, @ComponentScan, @Configuration.
public class CustomerApplication {

    public static void main(String[] args) {

        SpringApplication.run(CustomerApplication.class, args);
        //^^this starts the whole spring-Framework
    }
    @Bean
    //^^@Bean creates an object that is managed by the spring-IoC
    CommandLineRunner start(CustomerRepository customerRepository, RepositoryRestConfiguration repositoryRestConfiguration){
        return args -> {
    //^^CommandLineRunner is used to execute the code by running all beans/apps implementing the interface
            repositoryRestConfiguration.exposeIdsFor(Customer.class);
            //^^Set the list of domain types for which we will expose the ID value as a normal property.
            //vv Creating then saving new entries of customers.
            customerRepository.save(new Customer(null,"Idoumou","Idoumou@gmail.com"));
            customerRepository.save(new Customer(null,"Ahmedou","Ahmedou@gmail.com"));
            customerRepository.save(new Customer(null,"Bembe","Bembe@gmail.com"));
            customerRepository.save(new Customer(null,"Khalil","Khalil@gmail.com"));

                //vv uses the interface to get all customers and display them in the console
                customerRepository.findAll().forEach(customer -> {
                    System.out.println(customer.toString());
                });
        };
    }

}
