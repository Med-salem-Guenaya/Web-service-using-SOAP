//PROJET SPRING RestController (srv : Spring MVC)

package com.example.customer.web;

import com.example.customer.entities.Customer;
import com.example.customer.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import java.util.List;

@RestController
//^^Commenting this disables RestController and uses Spring-data or jax-rs instead.
//^^ @RestController marks a class as the request handler ( creates Restful web services using spring-MVC)
@RequestMapping("/company")
//^^Used to map HTTP requests to handler methods of MVC and REST controllers.
public class CustomerRestControllerAPI {
    @Autowired
    //^^Grants Automatic dependency injection.(Spring bean configuration file)
    private CustomerRepository customerRepository;
    @GetMapping(path = "/customers", produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
    //^^For mapping HTTP GET requests onto...      //^^define the acceptable formats for requests.
    //... specific handler methods, acts as a shortcut for @RequestMapping(method = RequestMethod. GET) .
    public List<Customer> customerList(){
        return customerRepository.findAll();
    }
    //^^ serves/sends all entries in the customers table

    @GetMapping(path = "customers/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Customer getOne(@PathVariable Long id){
        return customerRepository.findById(id).get();
    }
    //^^ serves/sends entry by id.

    //vv @PostMapping is used for mapping HTTP POST requests onto specific handler methods.
    @PostMapping(path = "/customers")
    public Customer save(@RequestBody Customer customer){
        return customerRepository.save(customer);
    }
    //^^ adds/saves the info provided in an entry in the table.

    //vv @PutMapping is used to map HTTP PUT requests onto specific handler methods.
    @PutMapping(path = "/customers/{id}")
    public Customer update(@RequestBody Customer customer,@PathVariable Long id){
        customer.setId(id);
        return customerRepository.save(customer);
    }
    //^^ modify/change the info/data that is already in the table as an entry by id.

    //vv @DeleteMapping maps the HTTP DELETE requests onto specific handler methods.
    @DeleteMapping(path = "/comptes/{id}")
    public void delete(@PathVariable Long id){
        customerRepository.deleteById(id);
    }
    //^^ delete/drop entries in the table by id.
}
