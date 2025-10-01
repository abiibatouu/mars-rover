package fr.univ_amu.m1info.mars_rover.simulator;

import fr.univ_amu.m1info.mars_rover.output.MarsRoverOutput;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MarsRoverServiceFilesTest {

    @TempDir
    Path temp;

    @Test
    void simulateFiles_reads_input_and_writes_output_yaml() throws Exception {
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
            """;
        Path in = temp.resolve("config.yml");
        Path out = temp.resolve("result.yml");
        Files.writeString(in, yamlIn);

        MarsRoverService.simulateFiles(in, out);

        assertTrue(Files.exists(out));
        String yamlOut = Files.readString(out);
        assertTrue(yamlOut.contains("percentageExplored"));
        MarsRoverOutput back = MarsRoverService.readOutputYaml(yamlOut);
        assertEquals(50.0, back.percentageExplored(), 0.0001); // (0,0) et (0,1) => 2/4
    }
}