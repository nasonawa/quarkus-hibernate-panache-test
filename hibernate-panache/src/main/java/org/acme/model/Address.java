package org.acme.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

@Entity
public class Address extends PanacheEntity {

    public String street;
    public String city;
    public String state;
    public String zipCode;
    public String country;

    @OneToOne(mappedBy = "address")
    public Customer customer;
}
