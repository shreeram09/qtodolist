package com.example.todolist.model;

import lombok.Data;

@Data
public class SubscriptionRequest {
    private int id;
    private int subscriberId;
    private int eventId;
    private String fi;
    private String brand;
    private String description;
}
