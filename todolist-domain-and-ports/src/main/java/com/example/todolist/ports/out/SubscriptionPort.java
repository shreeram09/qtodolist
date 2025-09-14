package com.example.todolist.ports.out;

import com.example.todolist.domain.Subscription;

import java.util.List;

public interface SubscriptionPort {
    boolean isDuplicate(Subscription subscription);
    int save(Subscription subscription);
    Subscription update(int id, Subscription subscription);
    boolean isPresent(int id);

    List<Subscription> fetchAll();
}
