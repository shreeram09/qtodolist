package com.example.todolist.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="subscription")
@Data
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "seq_subscription_id")
    @SequenceGenerator(name = "seq_subscription_id", sequenceName = "todo_list.seq_subscription_id", allocationSize = 1,initialValue = 1)
    private int id;

    @Column(name="subscriber")
    private int subscriberId;

    @Column(name="event")
    private int eventId;

    private String fi;

    private String brand;

    @Column(name="description")
    private String description;
}
