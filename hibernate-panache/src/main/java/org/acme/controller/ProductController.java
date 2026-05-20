package org.acme.controller;

import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.model.Product;

import java.math.BigDecimal;
import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {

    @GET
    public Uni<List<Product>> getAll() {
        return Product.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getById(@PathParam("id") Long id) {
        return Product.<Product>findById(id)
            .onItem().transform(product -> {
                if (product == null) {
                    return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(product).build();
            });
    }

    @GET
    @Path("/category/{categoryName}")
    public Uni<List<Product>> getByCategory(@PathParam("categoryName") String categoryName) {
        return Product.findByCategory(categoryName);
    }

    @GET
    @Path("/price-range")
    public Uni<List<Product>> getByPriceRange(
        @QueryParam("min") BigDecimal minPrice,
        @QueryParam("max") BigDecimal maxPrice
    ) {
        return Product.findByPriceRange(minPrice, maxPrice);
    }

    @GET
    @Path("/brand/{brand}")
    public Uni<List<Product>> getByBrand(@PathParam("brand") String brand) {
        return Product.findByBrand(brand);
    }

    @GET
    @Path("/in-stock")
    public Uni<List<Product>> getInStock() {
        return Product.findInStock();
    }

    @GET
    @Path("/top-selling")
    public Uni<List<Product>> getTopSelling(@QueryParam("limit") int limit) {
        int resultLimit = limit > 0 ? limit : 10;
        return Product.findTopSellingProducts(resultLimit);
    }

    @GET
    @Path("/search")
    public Uni<List<Product>> search(@QueryParam("keyword") String keyword) {
        return Product.searchByNameOrDescription(keyword);
    }

    @POST
    @WithTransaction
    public Uni<Response> create(Product product) {
        return product.persist()
            .onItem().transform(p -> Response.status(Response.Status.CREATED).entity(p).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> update(@PathParam("id") Long id, Product updatedProduct) {
        return Product.<Product>findById(id)
            .onItem().transformToUni(product -> {
                if (product == null) {
                    return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
                }
                product.name = updatedProduct.name;
                product.description = updatedProduct.description;
                product.price = updatedProduct.price;
                product.stockQuantity = updatedProduct.stockQuantity;
                product.brand = updatedProduct.brand;
                return product.persist()
                    .onItem().transform(p -> Response.ok(p).build());
            });
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> delete(@PathParam("id") Long id) {
        return Product.deleteById(id)
            .onItem().transform(deleted -> {
                if (deleted) {
                    return Response.noContent().build();
                }
                return Response.status(Response.Status.NOT_FOUND).build();
            });
    }
}
