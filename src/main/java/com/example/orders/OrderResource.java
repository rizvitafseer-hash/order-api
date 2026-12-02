package com.example.orders;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.Instant;
import java.util.UUID;

@Path("/api/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @GET
    @Path("/status")
    public Response status() {
        return Response.ok(
            new StatusResponse("UP", "order-service")
        ).build();
    }

    @POST
    public Response createOrder(OrderRequest request) {
        if (request == null ||
            request.customerId == null ||
            request.customerId.isBlank() ||
            request.amount <= 0) {
            return Response.status(400)
                .entity(new ErrorResponse("Invalid order request"))
                .build();
        }

        OrderResponse order = new OrderResponse(
            UUID.randomUUID().toString(),
            request.customerId,
            request.amount,
            "CREATED",
            Instant.now().toString()
        );

        return Response.status(201).entity(order).build();
    }

    public static class OrderRequest {
        public String customerId;
        public double amount;
    }

    public record OrderResponse(
        String orderId,
        String customerId,
        double amount,
        String status,
        String createdAt
    ) {}

    public record StatusResponse(String status, String service) {}

    public record ErrorResponse(String message) {}
}
