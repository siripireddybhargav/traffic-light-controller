
package com.example.traffic.model;
import java.time.Duration;
import java.util.Map;

public record Phase(Map<Direction, LightColor> lights, Duration duration) {}
