package fr.univ_amu.m1info.mars_rover.output;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import fr.univ_amu.m1info.mars_rover.input.Direction;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MarsRoverOutputYamlTest {

    @Test
    void serialize_and_deserialize_output_yaml() throws Exception {
        MarsRoverOutput out = new MarsRoverOutput(
                28.0,
                List.of(
                        new MarsRoverState(false, new Position(new Coordinates(1, 3), Direction.NORTH)),
                        new MarsRoverState(false, new Position(new Coordinates(4, 3), Direction.EAST))
                )
        );

        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        String yaml = mapper.writeValueAsString(out);

        // Sanity check on produced YAML
        assertTrue(yaml.contains("percentageExplored"));
        assertTrue(yaml.contains("finalRoverStates"));

        // Round-trip check
        MarsRoverOutput back = mapper.readValue(yaml, MarsRoverOutput.class);
        assertEquals(out, back);
    }
}