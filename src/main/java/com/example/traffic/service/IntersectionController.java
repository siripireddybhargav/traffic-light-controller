
package com.example.traffic.service;

import com.example.traffic.model.*;
import com.example.traffic.validator.PhaseValidator;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

public class IntersectionController {

    private final List<Phase> phases = new ArrayList<>();
    private final List<PhaseHistory> history = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private final ReentrantLock lock = new ReentrantLock();

    private int currentIndex = 0;
    private boolean paused = false;
    private Instant phaseStart;

    public IntersectionController(List<Phase> phases) {
        updatePhases(phases);
        this.phaseStart = Instant.now();
        scheduleNext();
    }

    private void scheduleNext() {
        Phase current = phases.get(currentIndex);
        scheduler.schedule(() -> {
            lock.lock();
            try {
                if (paused) return;
                history.add(new PhaseHistory(current, phaseStart, Instant.now()));
                currentIndex = (currentIndex + 1) % phases.size();
                phaseStart = Instant.now();
                scheduleNext();
            } finally { lock.unlock(); }
        }, current.duration().toSeconds(), TimeUnit.SECONDS);
    }

    public void updatePhases(List<Phase> newPhases) {
        if (newPhases == null || newPhases.isEmpty())
            throw new IllegalArgumentException("Phase list cannot be empty");
        newPhases.forEach(PhaseValidator::validate);
        lock.lock();
        try {
            phases.clear();
            phases.addAll(newPhases);
            currentIndex = 0;
        } finally { lock.unlock(); }
    }

    public Phase currentPhase() { return phases.get(currentIndex); }
    public List<PhaseHistory> history() { return history; }
    public void pause() { paused = true; }
    public void resume() { if (paused) { paused = false; scheduleNext(); } }
}
