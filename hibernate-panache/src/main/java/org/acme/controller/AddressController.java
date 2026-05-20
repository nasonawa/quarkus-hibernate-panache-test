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
import org.acme.model.Address;

import java.util.List;

@Path("/addresses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AddressController {

    @GET
    public Uni<List<Address>> getAll() {
        return Address.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getById(@PathParam("id") Long id) {
        return Address.<Address>findById(id)
            .onItem().transform(address -> {
                if (address == null) {
                    return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(address).build();
            });
    }

    @POST
    @WithTransaction
    public Uni<Response> create(Address address) {
        return address.persist()
            .onItem().transform(a -> Response.status(Response.Status.CREATED).entity(a).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> update(@PathParam("id") Long id, Address updatedAddress) {
        return Address.<Address>findById(id)
            .onItem().transformToUni(address -> {
                if (address == null) {
                    return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
                }
                address.street = updatedAddress.street;
                address.city = updatedAddress.city;
                address.state = updatedAddress.state;
                address.zipCode = updatedAddress.zipCode;
                address.country = updatedAddress.country;
                return address.persist()
                    .onItem().transform(a -> Response.ok(a).build());
            });
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> delete(@PathParam("id") Long id) {
        return Address.deleteById(id)
            .onItem().transform(deleted -> {
                if (deleted) {
                    return Response.noContent().build();
                }
                return Response.status(Response.Status.NOT_FOUND).build();
            });
    }
}
