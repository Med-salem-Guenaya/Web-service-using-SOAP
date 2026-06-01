//PROJET SPRING JAX-RS(Jersy Servlet)
package com.example.customer.web;

import com.example.customer.entities.Customer;
import com.example.customer.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
@Component
//^^@Component is an annotation that allows Spring to automatically detect our custom beans.
// In other words, without having to write any explicit code,
// Spring will: Scan our application for classes annotated with @Component.
// Instantiate them and inject any specified dependencies into them

//vv we define the url to access the application from.
@Path("/company")
public class CustomerRestJaxRSAPI {
    //vv @Autowired Grants Automatic dependency injection.(Spring bean configuration file).
    @Autowired
    private CustomerRepository customerRepository;
    //^^Creates an object( !!!!! not really !!!!! ) out of the class CustomerRepository ( can not make object out of interfaces )

    //vv maps/paths HTTP GET requests onto the defined method below.

    @Path("/customers")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Customer> customerList(){
        return customerRepository.findAll();
    }
    // serves/sends all entries in the customers table

    // maps/paths HTTP GET requests onto the defined method below if it was requested by id.
    @Path("/customers/{id}")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Customer getOne(@PathParam(value = "id") Long id){
        return customerRepository.findById(id).get();
    }
    // serves/sends entry by id.

    // maps/paths HTTP POST requests onto the defined method below.
    @Path("/customers")
    @POST
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Customer save(Customer customer){
        return customerRepository.save(customer);
    }
    // adds/saves the info provided in an entry in the table.

    // maps/paths HTTP PUT requests onto the defined method below following the id.
    @Path("/customers/{id}")
    @PUT
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Customer update(Customer customer,@PathParam("id") Long id){
        customer.setId(id);
        return customerRepository.save(customer);
    }
    // modify/change the info/data that is already in the table as an entry by id.

    // maps/paths HTTP DELETE requests onto the defined method below.
    @Path("/customers/{id}")
    @DELETE
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public void delete(@PathParam("id") Long id){
        customerRepository.deleteById(id);
    }
}
    // delete/drop entries in the table by id.