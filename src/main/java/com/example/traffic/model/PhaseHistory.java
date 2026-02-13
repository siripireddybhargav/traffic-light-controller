
package com.example.traffic.model;
import java.time.Instant;

public record PhaseHistory(Phase phase, Instant startedAt, Instant endedAt) {}
