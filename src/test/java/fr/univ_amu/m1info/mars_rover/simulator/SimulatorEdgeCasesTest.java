package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.input.*;
import fr.univ_amu.m1info.mars_rover.output.MarsRoverOutput;
import fr.univ_amu.m1info.mars_rover.output.MarsRoverState;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulatorEdgeCasesTest {

    @Test
    void spherical_kind_is_not_implemented() {
        MarsRoverInput input = new MarsRoverInput(
                new GridConfiguration(2, 2, GridKind.SPHERICAL),
                List.of(new RoverConfiguration(
                        new Position(new Coordinates(0, 0), Direction.NORTH),
                        List.of(Command.MOVE)
                ))
        );
        assertThrows(UnsupportedOperationException.class, () -> Simulator.run(input));
    }

    @Test
    void only_turns_do_not_change_explored_cells() {
        MarsRoverInput input = new MarsRoverInput(
                new GridConfiguration(3, 3, GridKind.RECTANGULAR),
                List.of(new RoverConfiguration(
                        new Position(new Coordinates(1, 1), Direction.NORTH),
                        List.of(Command.LEFT, Command.RIGHT, Command.RIGHT, Command.LEFT)
                ))
        );
        MarsRoverOutput out = Simulator.run(input);
        assertEquals(1, out.finalRoverStates().size());
        MarsRoverState s = out.finalRoverStates().get(0);
        assertFalse(s.isDestroyed());
        assertEquals(1, s.position().coordinates().x());
        assertEquals(1, s.position().coordinates().y());
        // Pourcentage = 1 case visitée sur 9 -> 11.111...
        assertEquals(100.0 / 9.0, out.percentageExplored(), 1e-6);
    }
}