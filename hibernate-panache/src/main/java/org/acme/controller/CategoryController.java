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
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.model.Category;

import java.util.List;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryController {

    @GET
    public Uni<List<Category>> getAll() {
        return Category.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getById(@PathParam("id") Long id) {
        return Category.<Category>findById(id)
            .onItem().transform(category -> {
                if (category == null) {
                    return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(category).build();
            });
    }

    @POST
    @WithTransaction
    public Uni<Response> create(Category category) {
        return category.persist()
            .onItem().transform(c -> Response.status(Response.Status.CREATED).entity(c).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> update(@PathParam("id") Long id, Category updatedCategory) {
        return Category.<Category>findById(id)
            .onItem().transformToUni(category -> {
                if (category == null) {
                    return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
                }
                category.name = updatedCategory.name;
                category.description = updatedCategory.description;
                return category.persist()
                    .onItem().transform(c -> Response.ok(c).build());
            });
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> delete(@PathParam("id") Long id) {
        return Category.deleteById(id)
            .onItem().transform(deleted -> {
                if (deleted) {
                    return Response.noContent().build();
                }
                return Response.status(Response.Status.NOT_FOUND).build();
            });
    }
}
