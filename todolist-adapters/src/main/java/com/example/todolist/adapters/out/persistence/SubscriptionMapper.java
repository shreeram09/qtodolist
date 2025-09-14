package com.example.todolist.adapters.out.persistence;

import com.example.todolist.domain.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta-cdi")
public interface SubscriptionMapper {

    com.example.todolist.adapters.out.persistence.entity.Subscription mapToEntity(Subscription domain);
    Subscription mapToDomain(com.example.todolist.adapters.out.persistence.entity.Subscription entity);
}
