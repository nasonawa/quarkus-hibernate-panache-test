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
import org.acme.model.Order;

import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderController {

    @GET
    public Uni<List<Order>> getAll() {
        return Order.listAll();
    }

    @GET
    @Path("/{id}")
    public Uni<Response> getById(@PathParam("id") Long id) {
        return Order.<Order>findById(id)
            .onItem().transform(order -> {
                if (order == null) {
                    return Response.status(Response.Status.NOT_FOUND).build();
                }
                return Response.ok(order).build();
            });
    }

    @POST
    @WithTransaction
    public Uni<Response> create(Order order) {
        return order.persist()
            .onItem().transform(o -> Response.status(Response.Status.CREATED).entity(o).build());
    }

    @PUT
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> update(@PathParam("id") Long id, Order updatedOrder) {
        return Order.<Order>findById(id)
            .onItem().transformToUni(order -> {
                if (order == null) {
                    return Uni.createFrom().item(Response.status(Response.Status.NOT_FOUND).build());
                }
                order.orderDate = updatedOrder.orderDate;
                order.status = updatedOrder.status;
                order.totalAmount = updatedOrder.totalAmount;
                return order.persist()
                    .onItem().transform(o -> Response.ok(o).build());
            });
    }

    @DELETE
    @Path("/{id}")
    @WithTransaction
    public Uni<Response> delete(@PathParam("id") Long id) {
        return Order.deleteById(id)
            .onItem().transform(deleted -> {
                if (deleted) {
                    return Response.noContent().build();
                }
                return Response.status(Response.Status.NOT_FOUND).build();
            });
    }
}
