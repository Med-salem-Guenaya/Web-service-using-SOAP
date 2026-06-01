package com.example.customer.repositories;

import com.example.customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
//^^Ok, so the short story is that you want to use the @RepositoryRestResource...
//...since this creates a HATEOAS service with Spring JPA. (im not gonna pretend that i fully understand that)
public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
