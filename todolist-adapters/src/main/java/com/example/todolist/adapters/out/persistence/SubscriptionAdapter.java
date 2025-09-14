package com.example.todolist.adapters.out.persistence;

import com.example.todolist.domain.Subscription;
import com.example.todolist.ports.out.SubscriptionPort;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class SubscriptionAdapter implements SubscriptionPort, PanacheRepository<com.example.todolist.adapters.out.persistence.entity.Subscription> {

    @Inject
    private SubscriptionMapper mapper;

    @Override
    public boolean isDuplicate(Subscription subscription) {
        return stream("subscriber = :subscriberId and eventId = :eventId and fi: = :fi and brand = :brand",
                Parameters.with("subscriberId", subscription.getSubscriberId())
                        .and("eventId", subscription.getEventId())
                        .and("fi", subscription.getFi())
                        .and("brand", subscription.getBrand()))
                .findAny()
                .isPresent();
    }

    @Override
    public int save(Subscription subscription) {
        var entity = mapper.mapToEntity(subscription);
        if(entity.getId() != 0) {
            getEntityManager().merge(entity);
        }
        persistAndFlush(entity);
        return entity.getId();
    }

    @Override
    public boolean isPresent(int id){
        return findByIdOptional(Long.valueOf(id)).isPresent();
    }

    @Override
    public List<Subscription> fetchAll() {
        return findAll().stream()
                .map(mapper::mapToDomain)
                .toList();
    }

    @Override
    public Subscription update(int id, Subscription subscription) {
        String query = "UPDATE Subscription s SET s.subscriberId = :subscriberId, s.eventId = :eventId, s.fi = :fi, s.brand = :brand, s.description = :description " +
                "WHERE s.id = :id";
        int updated = update(query,
                Parameters.with("subscriberId", subscription.getSubscriberId())
                        .and("eventId", subscription.getEventId())
                        .and("fi", subscription.getFi())
                        .and("brand", subscription.getBrand())
                        .and("description", subscription.getDescription())
                        .and("id", id));
        return updated > 0 ? subscription : null;
    }
}
