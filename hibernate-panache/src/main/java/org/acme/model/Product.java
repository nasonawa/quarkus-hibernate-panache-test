package org.acme.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import io.smallrye.mutiny.Uni;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import java.math.BigDecimal;
import java.util.List;

@Entity
public class Product extends PanacheEntity {

    public String name;
    public String description;
    public BigDecimal price;
    public Integer stockQuantity;
    public String brand;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "product_category",
        joinColumns = @JoinColumn(name = "product_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    public List<Category> categories;

    @OneToMany(mappedBy = "product")
    public List<OrderItem> orderItems;

    public static Uni<List<Product>> findByCategory(String categoryName) {
        return find("select p from Product p join p.categories c where c.name = ?1", categoryName).list();
    }

    public static Uni<List<Product>> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return find("price >= ?1 and price <= ?2", minPrice, maxPrice).list();
    }

    public static Uni<List<Product>> findByBrand(String brand) {
        return find("brand", brand).list();
    }

    public static Uni<List<Product>> findInStock() {
        return find("stockQuantity > 0").list();
    }

    public static Uni<List<Product>> findTopSellingProducts(int limit) {
        return find("select p from Product p join p.orderItems oi group by p.id order by count(oi.id) desc")
            .page(0, limit)
            .list();
    }

    public static Uni<List<Product>> searchByNameOrDescription(String keyword) {
        return find("lower(name) like lower(?1) or lower(description) like lower(?1)", "%" + keyword + "%").list();
    }
}
