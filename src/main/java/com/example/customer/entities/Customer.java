package com.example.customer.entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement
//^^This annotation allows the customer(postman) to use XML format.
@Entity
//^^.   indicates that this class is a JPA entity, is contains/represent rows in a database...
//....meaning it will not be managed by as spring-beans
@Data @NoArgsConstructor @AllArgsConstructor @ToString
//^^
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    //^^
    private Long id;
    private String name;
    private String email;

}
