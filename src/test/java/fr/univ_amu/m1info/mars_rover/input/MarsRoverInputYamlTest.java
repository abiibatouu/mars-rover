package fr.univ_amu.m1info.mars_rover.input;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MarsRoverInputYamlTest {
    @Test
    void parse_sample_config_yaml() throws Exception {
        String yaml = """
            grid:
              width: 5
              height: 5
              kind: RECTANGULAR
            rovers:
              - position:
                  coordinates: { x: 1, y: 2 }
                  orientation: NORTH
                commands: [LEFT, MOVE, LEFT, MOVE, LEFT, MOVE, LEFT, MOVE, MOVE]
            """;
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        MarsRoverInput input = mapper.readValue(yaml, MarsRoverInput.class);

        assertNotNull(input);
        assertEquals(5, input.grid().width());
        assertEquals(5, input.grid().height());
        assertEquals(GridKind.RECTANGULAR, input.grid().kind());

        assertEquals(1, input.rovers().size());
        RoverConfiguration r1 = input.rovers().get(0);
        assertEquals(1, r1.position().coordinates().x());
        assertEquals(2, r1.position().coordinates().y());
        assertEquals(Direction.NORTH, r1.position().orientation());
        assertEquals(
            List.of(Command.LEFT, Command.MOVE, Command.LEFT, Command.MOVE, Command.LEFT, Command.MOVE, Command.LEFT, Command.MOVE, Command.MOVE),
            r1.commands()
        );
    }
}