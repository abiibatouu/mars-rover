package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.input.*;
import fr.univ_amu.m1info.mars_rover.output.MarsRoverOutput;
import fr.univ_amu.m1info.mars_rover.output.MarsRoverState;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulatorTest {

    @Test
    void rectangular_grid_destroys_rover_on_exit_and_counts_exploration() {
        // Grid 2x2 => 4 cases. Rover visite (0,0) puis (0,1) puis tente de sortir par le nord => détruit.
        MarsRoverInput input = new MarsRoverInput(
                new GridConfiguration(2, 2, GridKind.RECTANGULAR),
                List.of(new RoverConfiguration(
                        new Position(new Coordinates(0, 0), Direction.NORTH),
                        List.of(Command.MOVE, Command.MOVE)
                ))
        );

        MarsRoverOutput out = Simulator.run(input);

        assertEquals(50.0, out.percentageExplored(), 0.0001); // 2 cases sur 4 => 50%
        assertEquals(1, out.finalRoverStates().size());
        MarsRoverState s = out.finalRoverStates().get(0);
        assertTrue(s.isDestroyed());
        assertEquals(0, s.position().coordinates().x());
        assertEquals(1, s.position().coordinates().y()); // dernière position valide
        assertEquals(Direction.NORTH, s.position().orientation());
    }

    @Test
    void toroidal_grid_wraps_on_edges() {
        // 4x4 toroïdal: depuis (0,0) vers l'ouest => (3,0), depuis (0,0) vers le sud => (0,3)
        MarsRoverInput input = new MarsRoverInput(
                new GridConfiguration(4, 4, GridKind.TOROIDAL),
                List.of(
                        new RoverConfiguration(new Position(new Coordinates(0, 0), Direction.WEST), List.of(Command.MOVE)),
                        new RoverConfiguration(new Position(new Coordinates(0, 0), Direction.SOUTH), List.of(Command.MOVE))
                )
        );

        MarsRoverOutput out = Simulator.run(input);

        assertEquals(2, out.finalRoverStates().size());
        var s1 = out.finalRoverStates().get(0);
        assertFalse(s1.isDestroyed());
        assertEquals(3, s1.position().coordinates().x());
        assertEquals(0, s1.position().coordinates().y());

        var s2 = out.finalRoverStates().get(1);
        assertFalse(s2.isDestroyed());
        assertEquals(0, s2.position().coordinates().x());
        assertEquals(3, s2.position().coordinates().y());
    }
}