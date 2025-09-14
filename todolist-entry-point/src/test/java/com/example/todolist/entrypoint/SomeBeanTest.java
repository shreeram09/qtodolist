package com.example.todolist.entrypoint;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class SomeBeanTest {

    @Inject
    SomeBean someBean;  // This will cause InactiveBeanException

    @Test
    void testSomeBean() {
        // This test will fail with InactiveBeanException
        System.out.println("If you see this, the test passed (which means it shouldn't have!)");
    }
}
