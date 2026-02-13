
package com.example.traffic.validator;
import com.example.traffic.model.*;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class PhaseValidatorTest {

    @Test
    void shouldRejectConflictingGreen() {
        Phase phase = new Phase(
            Map.of(Direction.NORTH, LightColor.GREEN,
                   Direction.EAST, LightColor.GREEN),
            Duration.ofSeconds(10));
        assertThrows(IllegalStateException.class, () -> PhaseValidator.validate(phase));
    }
}
