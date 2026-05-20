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
import org.acme.model.OrderItem;

import java.util.List;

@Path("/order-items")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderItemController {

    @GET
    public Uni<List<OrderItem>> getAll() {
        return OrderItem.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getById(@PathParam("id") Long id) {
        return OrderItem.<OrderItem>findById(id)
            .onItem().transform(orderItem -> {
                if (orderItem == null) {
                    return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(orderItem).build();
            });
    }

    @POST
    @WithTransaction
    public Uni<Response> create(OrderItem orderItem) {
        return orderItem.persist()
            .onItem().transform(oi -> Response.status(Response.Status.CREATED).entity(oi).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> update(@PathParam("id") Long id, OrderItem updatedOrderItem) {
        return OrderItem.<OrderItem>findById(id)
            .onItem().transformToUni(orderItem -> {
                if (orderItem == null) {
                    return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
                }
                orderItem.quantity = updatedOrderItem.quantity;
                orderItem.unitPrice = updatedOrderItem.unitPrice;
                orderItem.subtotal = updatedOrderItem.subtotal;
                return orderItem.persist()
                    .onItem().transform(oi -> Response.ok(oi).build());
            });
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> delete(@PathParam("id") Long id) {
        return OrderItem.deleteById(id)
            .onItem().transform(deleted -> {
                if (deleted) {
                    return Response.noContent().build();
                }
                return Response.status(Response.Status.NOT_FOUND).build();
            });
    }
}
