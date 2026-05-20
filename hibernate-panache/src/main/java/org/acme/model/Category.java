package org.acme.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import java.util.List;

@Entity
public class Category extends PanacheEntity {

    public String name;
    public String description;

    @ManyToMany(mappedBy = "categories")
    public List<Product> products;
}
