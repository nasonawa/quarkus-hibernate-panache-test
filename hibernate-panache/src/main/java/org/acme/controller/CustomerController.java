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
import org.acme.model.Customer;

import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerController {

    @GET
    public Uni<List<Customer>> getAll() {
        return Customer.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getById(@PathParam("id") Long id) {
        return Customer.<Customer>findById(id)
            .onItem().transform(customer -> {
                if (customer == null) {
                    return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(customer).build();
            });
    }

    @POST
    @WithTransaction
    public Uni<Response> create(Customer customer) {
        return customer.persist()
            .onItem().transform(c -> Response.status(Response.Status.CREATED).entity(c).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> update(@PathParam("id") Long id, Customer updatedCustomer) {
        return Customer.<Customer>findById(id)
            .onItem().transformToUni(customer -> {
                if (customer == null) {
                    return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
                }
                customer.firstName = updatedCustomer.firstName;
                customer.lastName = updatedCustomer.lastName;
                customer.email = updatedCustomer.email;
                customer.phone = updatedCustomer.phone;
                return customer.persist()
                    .onItem().transform(c -> Response.ok(c).build());
            });
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> delete(@PathParam("id") Long id) {
        return Customer.deleteById(id)
            .onItem().transform(deleted -> {
                if (deleted) {
                    return Response.noContent().build();
                }
                return Response.status(Response.Status.NOT_FOUND).build();
            });
    }
}
