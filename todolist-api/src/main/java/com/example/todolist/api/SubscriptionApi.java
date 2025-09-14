package com.example.todolist.api;

import com.example.todolist.model.SubscriptionRequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameters;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;

@Path("/subscriptions")
public interface SubscriptionApi {

    @POST
    @Path("/")
    Response add(SubscriptionRequest request);

    @PUT
    @Path("/{id}")
    Response update(@PathParam("id") int id, SubscriptionRequest request);

    @GET
    @Path("/")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "List of Subscriptions retrieved successfully")
    })
    Response list();
}
