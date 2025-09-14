package com.example.todolist.adapters.in.resource.mapper;

import com.example.todolist.domain.Subscription;
import com.example.todolist.model.SubscriptionRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta-cdi")
public interface SubscriptionMapper {

    Subscription mapToDomain(SubscriptionRequest request);
}
