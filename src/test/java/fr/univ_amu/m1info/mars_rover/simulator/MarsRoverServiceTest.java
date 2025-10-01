package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.output.MarsRoverOutput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MarsRoverServiceTest {

    @Test
    void simulate_from_yaml_and_write_output_yaml() throws Exception {
        // Grille 2x2 toroïdale => 4 cases
        // R1: (0,0,N) -> MOVE => (0,1)
        // R2: (1,1,E) -> MOVE => wrap -> (0,1)
        // Cases explorées: (0,0), (0,1), (1,1) => 3/4 = 75%
        String yamlIn = """
            grid:
              width: 2
              height: 2
              kind: TOROIDAL
            rovers:
              - position:
                  coordinates: { x: 0, y: 0 }
                  orientation: NORTH
                commands: [MOVE]
              - position:
                  coordinates: { x: 1, y: 1 }
                  orientation: EAST
                commands: [MOVE]
            """;

        MarsRoverOutput out = MarsRoverService.simulateFromYaml(yamlIn);

        assertEquals(75.0, out.percentageExplored(), 0.0001);
        assertEquals(2, out.finalRoverStates().size());
        // R1
        assertFalse(out.finalRoverStates().get(0).isDestroyed());
        assertEquals(0, out.finalRoverStates().get(0).position().coordinates().x());
        assertEquals(1, out.finalRoverStates().get(0).position().coordinates().y());
        // R2
        assertFalse(out.finalRoverStates().get(1).isDestroyed());
        assertEquals(0, out.finalRoverStates().get(1).position().coordinates().x());
        assertEquals(1, out.finalRoverStates().get(1).position().coordinates().y());

        // Écriture YAML + relecture
        String yamlOut = MarsRoverService.writeOutputYaml(out);
        assertTrue(yamlOut.contains("percentageExplored"));
        assertTrue(yamlOut.contains("finalRoverStates"));
        MarsRoverOutput roundTrip = MarsRoverService.readOutputYaml(yamlOut);
        assertEquals(out, roundTrip);
    }
}