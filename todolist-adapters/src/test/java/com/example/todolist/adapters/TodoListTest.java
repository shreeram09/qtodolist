package com.example.todolist.adapters;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@QuarkusTest
public class TodoListTest {

    @Inject
    private EntityManager em;

    @Test
    @Transactional
    public void check_large_text() {
        Sample s = new Sample();
        s.setDescription("Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                "Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. " +
                "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat." +
                "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur.");
        s.setSummary("This is a short summary");
        em.persist(s);
        assertNotNull(s.getId());
        System.out.println("Sample persisted with id: " + s.getId());
        long length = em.createQuery("select length(s.description) from Sample s where s.id = :id", Integer.class)
                .setParameter("id", s.getId())
                .getSingleResult()
                .longValue();
        assertTrue(length > 255);

    }

    @Test
    @Transactional
    public void check_null_parameter() {
        Sample s = new Sample();
        s.setDescription(null);
        s.setSummary("This is a short summary");
        s.persist();
        assertNotNull(s.getId());
        Sample t = new Sample();
        t.setDescription("demo");
        t.setSummary("This is a short summary");
        t.persist();
        assertNotNull(t.getId());
        List<Sample> res = em.createQuery(
                "where id != :id " +
                        "and ((:description is null and description is null) or description = :description)", Sample.class)
                .setParameter("id", t.getId())
                .setParameter("description", s.getDescription())
                .getResultList();
        res.forEach(System.out::println);
    }
    @Test
    @Transactional
    public void check_null_parameter_with_criteria_builder() {
        Sample s = new Sample();
        s.setDescription(null);
        s.setSummary("This is a short summary");
        s.persist();
        assertNotNull(s.getId());

        Sample t = new Sample();
        t.setDescription("demo");
        t.setSummary("This is a short summary");
        t.persist();
        assertNotNull(t.getId());

        Sample u = new Sample();
        u.persist();
        assertNotNull(u.getId());

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Sample> query = cb.createQuery(Sample.class);
        Root<Sample> root = query.from(Sample.class);

        Predicate idNotEqual = cb.notEqual(root.get("id"), u.getId());
        Predicate descriptionMatch = cb.or(
            cb.and(cb.isNull(cb.parameter(String.class, "description")), cb.isNull(root.get("description"))),
            cb.equal(root.get("description"), cb.parameter(String.class, "description"))
        );

        query.select(root).where(cb.and(idNotEqual, descriptionMatch));

        List<Sample> res = em.createQuery(query)
                .setParameter("description", null)
                .getResultList();

        res.forEach(System.out::println);
    }
}
