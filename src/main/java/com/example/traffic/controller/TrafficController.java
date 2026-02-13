
package com.example.traffic.controller;

import com.example.traffic.model.*;
import com.example.traffic.service.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/intersections")
public class TrafficController {

    private final IntersectionManager manager;

    public TrafficController(IntersectionManager manager) {
        this.manager = manager;
    }

    @PostMapping("/{id}")
    public void create(@PathVariable String id, @RequestBody List<Phase> phases) {
        manager.create(id, phases);
    }

    @PutMapping("/{id}/phases")
    public void update(@PathVariable String id, @RequestBody List<Phase> phases) {
        manager.get(id).updatePhases(phases);
    }

    @PostMapping("/{id}/pause")
    public void pause(@PathVariable String id) {
        manager.get(id).pause();
    }

    @PostMapping("/{id}/resume")
    public void resume(@PathVariable String id) {
        manager.get(id).resume();
    }

    @GetMapping("/{id}/current")
    public Phase current(@PathVariable String id) {
        return manager.get(id).currentPhase();
    }

    @GetMapping("/{id}/history")
    public List<PhaseHistory> history(@PathVariable String id) {
        return manager.get(id).history();
    }
}
