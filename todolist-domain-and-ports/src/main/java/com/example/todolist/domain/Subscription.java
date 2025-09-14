package com.example.todolist.domain;

import lombok.Data;

@Data
public class Subscription {

    private int subscriberId;
    private int eventId;
    private String fi;
    private String brand;
    private String description;
}
