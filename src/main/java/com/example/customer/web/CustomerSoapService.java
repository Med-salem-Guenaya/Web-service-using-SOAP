//PROJET SPRING JAX-RS(Jersy Servlet) + SOAP
package com.example.customer.web;

import com.example.customer.entities.Customer;
import com.example.customer.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
@Component
//^^@Component is an annotation that allows Spring to automatically detect our custom beans.
// In other words, without having to write any explicit code,
// Spring will: Scan our application for classes annotated with @Component.
// Instantiate them and inject any specified dependencies into them

@WebService(serviceName = "CustomerSOAP")
//^^ @WebService
public class CustomerSoapService {
    //vv @Autowired Grants Automatic dependency injection.(Spring bean configuration file).
    @Autowired
    private CustomerRepository customerRepository;
    //^^Creates an object( !!!!! not really !!!!! ) out of the class CustomerRepository ( can not make object out of interfaces )

    //vv maps/paths HTTP GET requests onto the defined method below.
    @WebMethod
    public List<Customer> customerList() {
        return customerRepository.findAll();
    }
    // serves/sends all entries in the customers table

    // maps/paths HTTP GET requests onto the defined method below if it was requested by id.
    @WebMethod              //vv we use @WebParam instead of @PathParam for SOAP
    public Customer getOne(@WebParam(name = "id") Long id) {
        return customerRepository.findById(id).get();
    }
    // serves/sends entry by id.

    //

}