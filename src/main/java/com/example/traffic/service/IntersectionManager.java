
package com.example.traffic.service;

import com.example.traffic.exception.NotFoundException;
import com.example.traffic.model.Phase;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class IntersectionManager {

    private final Map<String, IntersectionController> map = new ConcurrentHashMap<>();

    public void create(String id, List<Phase> phases) {
        if (map.containsKey(id))
            throw new IllegalArgumentException("Intersection already exists");
        map.put(id, new IntersectionController(phases));
    }

    public IntersectionController get(String id) {
        var controller = map.get(id);
        if (controller == null)
            throw new NotFoundException("Intersection not found");
        return controller;
    }
}
