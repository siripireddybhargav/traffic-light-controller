
package com.example.traffic.validator;

import com.example.traffic.model.*;

public class PhaseValidator {
    public static void validate(Phase phase) {
        if (phase.lights() == null || phase.lights().isEmpty())
            throw new IllegalArgumentException("Lights cannot be empty");

        boolean nsGreen =
            phase.lights().get(Direction.NORTH) == LightColor.GREEN ||
            phase.lights().get(Direction.SOUTH) == LightColor.GREEN;

        boolean ewGreen =
            phase.lights().get(Direction.EAST) == LightColor.GREEN ||
            phase.lights().get(Direction.WEST) == LightColor.GREEN;

        if (nsGreen && ewGreen)
            throw new IllegalStateException("Conflicting directions cannot be green");
    }
}
