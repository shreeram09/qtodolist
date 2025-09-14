package com.example.todolist.adapters;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

@QuarkusTest
class PropConfigTest {

     @Inject
     PropConfig propConfig;

     @Test
     void test() {
         Map<String, List<String>> rolePaths = propConfig.role();
         System.out.println(rolePaths.size());
         rolePaths.forEach((key, value) -> System.out.println(key + ":" + value));
     }

    @Test
    void test1() {
        Map<String, List<String>> rolePaths = propConfig.role();
        System.out.println(rolePaths.size());
        rolePaths.forEach((key, value) -> System.out.println(key + ":" + value));
    }
}