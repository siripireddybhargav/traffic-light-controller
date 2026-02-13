
package com.example.traffic.service;
import com.example.traffic.model.*;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class IntersectionControllerTest {

    @Test
    void shouldPauseAndResume() {
        Phase phase = new Phase(
            Map.of(Direction.NORTH, LightColor.GREEN),
            Duration.ofSeconds(1));

        IntersectionController controller = new IntersectionController(List.of(phase));
        controller.pause();
        controller.resume();
        assertNotNull(controller.currentPhase());
    }
}
