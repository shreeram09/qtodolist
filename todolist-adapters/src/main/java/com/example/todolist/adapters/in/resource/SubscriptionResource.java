package com.example.todolist.adapters.in.resource;

import com.example.todolist.adapters.in.resource.mapper.SubscriptionMapper;
import com.example.todolist.api.SubscriptionApi;
import com.example.todolist.model.SubscriptionRequest;
import com.example.todolist.ports.out.SubscriptionPort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class SubscriptionResource implements SubscriptionApi {

    @Inject
    private SubscriptionMapper mapper;

    @Inject
    private SubscriptionPort port;

    @Transactional
    @Override
    public Response add(SubscriptionRequest request) {
        var domain = mapper.mapToDomain(request);
        if(port.isPresent(request.getId())) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Subscription with id " + request.getId() + " already exists")
                    .build();
        }
        var saved = port.save(domain);
        return saved!=0 ? Response.ok(saved).build() :
                Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("Subscription with id " + request.getId() + " could not be created")
                .build();
    }

    @Transactional
    @Override
    public Response update(int id, SubscriptionRequest request) {
        if(!port.isPresent(id)){
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Subscription with id " + id + " not found")
                    .build();
        }
        if(port.isDuplicate(mapper.mapToDomain(request))) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Subscription with id " + id + " already exists")
                    .build();
        }
        var result = port.update(id, mapper.mapToDomain(request));
        return result != null ? Response.ok(result).build() : Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Subscription with id " + id + " could not be updated")
                .build();
    }

    @Override
    public Response list() {
        return Response.ok(port.fetchAll()).build();
    }
}
