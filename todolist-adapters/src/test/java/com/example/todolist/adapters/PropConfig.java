package com.example.todolist.adapters;

import io.smallrye.config.ConfigMapping;

import java.util.List;
import java.util.Map;

@ConfigMapping(prefix = "my.whitelist")
public interface PropConfig {

    Map<String, List<String>> role();
}
